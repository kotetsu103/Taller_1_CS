class Logger:
    _instancia = None

    def __new__(cls):
        if cls._instancia is None:
            cls._instancia = super().__new__(cls)
            cls._instancia.logs = []
        return cls._instancia

    def log(self, mensaje):
        self.logs.append(mensaje)
        print(f"📝 Log: {mensaje}")

logger1 = Logger()
logger2 = Logger()

logger1.log("Primer mensaje")
logger2.log("Segundo mensaje")

print("¿Son la misma instancia?", logger1 is logger2)