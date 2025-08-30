from abc import ABC, abstractmethod

class Comunicacion(ABC):
    @abstractmethod
    def enviar(self, mensaje): pass

class Email(Comunicacion):
    def enviar(self, mensaje): print(f"Enviando Email: {mensaje}")

class SMS(Comunicacion):
    def enviar(self, mensaje): print(f"Enviando SMS: {mensaje}")

class Push(Comunicacion):
    def enviar(self, mensaje): print(f"Enviando Notificación Push: {mensaje}")

class ComunicacionFactory:
    def crear(self, tipo):
        if tipo == "email": return Email()
        if tipo == "sms": return SMS()
        if tipo == "push": return Push()
        raise ValueError("Tipo no válido")

factory = ComunicacionFactory()
c1 = factory.crear("email")
c2 = factory.crear("sms")
c3 = factory.crear("push")

c1.enviar("Hola Email")
c2.enviar("Hola SMS")
c3.enviar("Hola Push")