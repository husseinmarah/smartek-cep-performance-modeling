# Performance Modeling Artifacts

This repository contains some artifacts used for evaluating SMARTEK-CPS platform reasoning types.

The materials are organized into two performance modeling parts to support reproducible evaluation:
- Knowledge Graph (KG): ontology bundles, hybrid RDF datasets, and SPARQL operations.
- Complex Event Processing (CEP): event pattern statements and runtime agent code.

## Performance Modeling Parts

### 1) Knowledge Graph (KG)
- Scope: semantic representation and graph reasoning.
- Assets:
  - Ontological model bundles (`classes.ttl`, `properties.ttl`, `individuals.ttl`).
  - Generated hybrid RDF datasets at multiple scales.
  - SPARQL query/update workloads from simple lookups to complex graph traversals.

### 2) Complex Event Processing (CEP)
- Scope: streaming/event-driven detection and temporal pattern evaluation.
- Assets:
  - CEP statements for collision-related event logic.
  - Java runtime agent integration for executing CEP workflows.

## Artifact Contents

### KG Artifacts: Ontology and RDF Datasets
- `knowledge_graph/*/bundle/classes.ttl`
  - Ontology class definitions.
- `knowledge_graph/*/bundle/properties.ttl`
  - Object/data property definitions.
- `knowledge_graph/*/bundle/individuals.ttl`
  - Instance-level triples.

Dataset scales included in this repository:
- `~1000_triples`
- `~14,000_triples`
- `~140,000_triples`

### KG Artifacts: SPARQL Evaluation Suite
Located under `knowledge_graph/SPARQL_Operations_Examples/`:
- `SPARQL_Query_Simple.sparql`: direct/basic retrieval patterns.
- `SPARQL_Query_Complex.sparql`: multi-hop and structurally rich graph traversals.
- `SPARQL_Update_Simple.sparql`: basic update operations.
- `SPARQL_Update_Complex.sparql`: advanced update operations.
- `End_2_End_Filtered_Query.sparql`: scenario-style filtered query flow.
- `End_2_End_Unfiltered_Query.sparql`: scenario-style unfiltered query flow.

### CEP Artifacts
- `complex_event_processing/CollisionDetectionStatementX.java`
  - CEP statement logic used for collision-related event detection experiments.
- `complex_event_processing/PositionDeviationStatement.java`
  - CEP statement logic used for detecting robots position deviations.
- `complex_event_processing/EsperAgent.java`
  - Java agent for running CEP workflows (Esper-based runtime integration).

### Notes

- The `~` prefix in dataset folders indicates approximate triple counts.
- Use the same store and query engine settings across runs to ensure fair benchmarking.
- Most the artifact were use to conduct the performance modeling on single components and also in the end-to-end evaluation that includes all the components of SMARTEK-CPS platform.
