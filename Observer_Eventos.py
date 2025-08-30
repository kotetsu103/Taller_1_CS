class Observador:
    def actualizar(self, evento): pass

class Usuario(Observador):
    def __init__(self, nombre): self.nombre = nombre
    def actualizar(self, evento):
        print(f"{self.nombre} recibió notificación: {evento}")

class Evento:
    def __init__(self): self.subscriptores = []
    def suscribir(self, obs): self.subscriptores.append(obs)
    def notificar(self, evento):
        for obs in self.subscriptores: obs.actualizar(evento)

evento = Evento()
evento.suscribir(Usuario("Ana"))
evento.suscribir(Usuario("Luis"))

evento.notificar("Evento deportivo iniciado")