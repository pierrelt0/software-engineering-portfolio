"""Selected document-ranking functions from Company Brain 0.1.0.

The three functions below are extracted from engine.py; unrelated application
code is intentionally omitted. The self-checks use fictional documents and
were added for this public portfolio on December 18, 2026.
This is keyword ranking, not an embedding model or full document system.
"""
import math
import re
from collections import Counter

STOP = set("a an the can could may is are was were do does did i we you it of to in for on how what which when where who why should our my and or with about please tell me".split())

def terms(text):
    return [w for w in re.findall(r"[^\W_]+", text.casefold()) if w not in STOP]


def passages(content):
    for paragraph in re.split(r"\n+", content):
        words = paragraph.split()
        for start in range(0, len(words), 140):
            yield " ".join(words[start:start + 150])


def rank(docs, question):
    query = set(terms(question))
    candidates = []
    for source in docs:
        for i, passage in enumerate(passages(source["text"]), 1):
            counts = Counter(terms(passage))
            matches = query & counts.keys()
            required = min(2, len(query))
            if required and len(matches) >= required and len(matches) / len(query) >= 0.55:
                score = sum(1 + math.log(counts[word]) for word in matches) / math.sqrt(max(len(counts), 1))
                candidates.append((score, source, i, passage))
    return sorted(candidates, key=lambda row: row[0], reverse=True)[:8]


if __name__ == "__main__":
    documents = [
        {"text": "Inspect cable insulation before electrical installation."},
        {"text": "Submit the travel expense report to accounting."},
    ]
    results = rank(documents, "cable insulation")
    assert results and results[0][1] == documents[0]
    assert not rank(documents, "hydraulic pump")
    assert not rank(documents, "what is the")
    print("All 3 document ranking checks passed.")
