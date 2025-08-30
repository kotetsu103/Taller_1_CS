class Estado:
    def reproducir(self): pass

class Reproduciendo(Estado):
    def reproducir(self): print("Reproduciendo música")

class Pausado(Estado):
    def reproducir(self): print("Música en pausa")

class Detenido(Estado):
    def reproducir(self): print("Música detenida")

class Reproductor:
    def __init__(self):
        self.estado = Detenido()
    def set_estado(self, estado):
        self.estado = estado
    def ejecutar(self):
        self.estado.reproducir()

rep = Reproductor()
rep.ejecutar()
rep.set_estado(Reproduciendo())
rep.ejecutar()
rep.set_estado(Pausado())
rep.ejecutar()