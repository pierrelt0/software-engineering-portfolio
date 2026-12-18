"use strict";
// Independent, synthetic demonstration; no customer data, network or live orders.
const assert = require("node:assert/strict");

const requests = new Map();
const audit = [];
const allowedItems = { en: "Cable", ar: "كابل" };
const managers = new Set(["manager-demo"]);

function record(event, id, actor) {
  audit.push({ event, id, actor, at: new Date().toISOString() });
}

function submit(input) {
  if (!input || typeof input.id !== "string" || !input.id.trim() ||
      typeof input.requester !== "string" || !input.requester.trim() ||
      !Number.isSafeInteger(input.quantity) || input.quantity < 1 ||
      !Object.hasOwn(allowedItems, input.language) || input.item !== "cable") {
    throw new Error("Invalid or unsupported request");
  }
  const previous = requests.get(input.id);
  if (previous) {
    for (const key of ["requester", "quantity", "language", "item"]) {
      if (previous[key] !== input[key]) throw new Error("Conflicting request ID");
    }
    return { ...previous, duplicate: true };
  }
  const request = {
    id: input.id, requester: input.requester, quantity: input.quantity,
    language: input.language, item: input.item,
    description: allowedItems[input.language], status: "pending_approval"
  };
  requests.set(request.id, request);
  record("submitted", request.id, request.requester);
  return { ...request, duplicate: false };
}

function approve(id, actor) {
  const request = requests.get(id);
  if (!request) throw new Error("Unknown request");
  if (!managers.has(actor) || actor === request.requester) {
    record("denied", id, actor);
    throw new Error("Independent manager approval required");
  }
  if (request.status !== "pending_approval") throw new Error("Already resolved");
  request.status = "approved";
  record("approved", id, actor);
  return { ...request };
}

function prepareOrder(id) {
  const request = requests.get(id);
  if (!request || request.status !== "approved") {
    throw new Error("Order preparation blocked: no approval");
  }
  return { requestId: id, item: request.item, quantity: request.quantity,
    mode: "dry_run", externalAction: false };
}

// Executable acceptance checks using synthetic data only.
const input = { id: "REQ-DEMO-001", requester: "site-demo", quantity: 3,
  language: "ar", item: "cable" };
assert.equal(submit(input).status, "pending_approval");
assert.equal(submit(input).description, "كابل");
assert.equal(submit(input).duplicate, true);
assert.throws(() => submit({ ...input, quantity: 4 }), /Conflicting/);
assert.throws(() => submit({ ...input, id: "BAD", quantity: -1 }), /Invalid/);
assert.throws(() => prepareOrder(input.id), /blocked/);
assert.throws(() => approve(input.id, "site-demo"), /manager approval/);
assert.equal(approve(input.id, "manager-demo").status, "approved");
assert.throws(() => approve(input.id, "manager-demo"), /Already resolved/);
assert.deepEqual(prepareOrder(input.id), { requestId: input.id, item: "cable",
  quantity: 3, mode: "dry_run", externalAction: false });
assert.deepEqual(audit.map(e => e.event), ["submitted", "denied", "approved"]);
console.log("All 11 acceptance checks passed.");
console.log(JSON.stringify({ request: requests.get(input.id), audit,
  orderPreview: prepareOrder(input.id) }, null, 2));
