# Práctica 9: Integración continua con GitHub Actions

## Entregables

| Entregable del enunciado | Archivo o enlace |
|---|---|
| Documento PDF explicando el trabajo realizado | [P9_Joel_Ojeda_Santana.pdf](P9_Joel_Ojeda_Santana.pdf) |
| Archivo de workflow | [.github/workflows/ci.yml](.github/workflows/ci.yml) |
| Ejecución fallida | [Cobertura del 33 %](https://github.com/tscd-pracs-joel/P9/actions/runs/52451603447) |
| Corrección | [Pull request con las pruebas](https://github.com/tscd-pracs-joel/P9/pull/1) |
| Ejecución correcta | [Cobertura del 100 %](https://github.com/tscd-pracs-joel/P9/actions/runs/52452082023) |
| Reporte de cobertura generado por el pipeline | [informe-cobertura/](informe-cobertura/) |

El código parte del proyecto [pathfinder](https://github.com/ulpgcjj/pathfinder), cuyo historial se conserva.

## Reproducir en local

Requiere Java 21 o posterior y Maven:

```bash
mvn clean verify
```

El informe de cobertura se genera en `target/site/jacoco/index.html`.
