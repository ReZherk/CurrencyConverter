# 💱 Conversor de Monedas - Oracle Next Education (ONE)

Este proyecto fue desarrollado como parte del desafío propuesto por **Alura Latam** en colaboración con la iniciativa **Oracle Next Education (ONE)**.
El objetivo es construir un conversor de monedas funcional utilizando **Java** y una API pública de tasas de cambio.

---

## 🚀 Tecnologías utilizadas

* ☕ **Java JDK 24**
* 🛠️ **IntelliJ IDEA**
* 📦 **Gson** (Google JSON library)
* 🌐 **ExchangeRate API v6**
* 🔗 **Java HTTP Client** (`java.net.http`)

---

## 📦 Estructura del proyecto

El proyecto está organizado en paquetes para mantener una arquitectura clara y modular:

```
currencyConverter/
├── .idea/                          # Configuración del IDE (IntelliJ)
│   ├── gson_2_13_1.xml
│   ├── misc.xml
│   ├── modules.xml
│   ├── vcs.xml
│   └── workspace.xml
│
├── out/                            # Archivos compilados
│   └── production/
│       └── currencyConverter/
│           ├── conversiones/
│           ├── model/
│           └── Principal.class
│
├── src/                            # Código fuente
│   ├── conversiones/
│   │   ├── DolarAPesoArgentino.java
│   │   ├── PesoArgentinoADolar.java
│   │   ├── DolarARealBrasileño.java
│   │   ├── RealBrasileñoADolar.java
│   │   ├── DolarAPesoColombiano.java
│   │   └── PesoColombianoADolar.java
│   │
│   ├── model/
│   │   └── Campos.java
│   │
│   └── Principal.java
│
├── .gitignore                      # Exclusiones de archivos para Git
├── currencyConverter.iml          # Archivo de módulo de IntelliJ
└── README.md                       # Documentación del proyecto
```