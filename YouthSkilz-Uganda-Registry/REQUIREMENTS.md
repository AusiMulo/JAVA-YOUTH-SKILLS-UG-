# Assessment coverage — 30 marks

## a) Custom class and conditional branching — 7 marks
`src/YouthParticipant.java`: private attributes, constructor, accessors,
validated setters, `toString()`, `if / else if / else` grant evaluation and a
`switch` for skill tracks. National ID is set privately during construction;
computed balance and status are deliberately read-only to preserve invariants.

## b) Collection storage and iteration — 8 marks
`src/YouthRegistryManager.java`: a typed `ArrayList<YouthParticipant>`,
registration of multiple objects, and `listAll()` with an enhanced for-each
loop displaying every field and total/eligible/pending/ineligible counts.

## c) Lookup and match verification — 7 marks
`findByNationalId(String id)` guards null/empty input, trims the ID and uses
`equalsIgnoreCase` inside a loop. `displayLookup` prints the complete matching
record or an explicit not-found message. Registration rejects duplicate IDs.

## d) Controlled processing loop and termination — 8 marks
`src/Main.java`: Scanner-based `while` menu with all five required choices,
`switch` processing, repeated validated input prompts, range checks and graceful
exit. End-of-input is handled. Try-with-resources guarantees Scanner closure.

## Scope
This is an academic, in-memory application. Grant policy and sample records are
illustrative. No official identity verification or mobile-money payment occurs.
