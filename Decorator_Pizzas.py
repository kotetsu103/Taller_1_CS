class Pizza:
    def descripcion(self): return "Pizza básica"
    def costo(self): return 5

class DecoradorPizza(Pizza):
    def __init__(self, pizza): self._pizza = pizza

class QuesoExtra(DecoradorPizza):
    def descripcion(self): return self._pizza.descripcion() + " + queso extra"
    def costo(self): return self._pizza.costo() + 2

class Pepperoni(DecoradorPizza):
    def descripcion(self): return self._pizza.descripcion() + " + pepperoni"
    def costo(self): return self._pizza.costo() + 3

pizza = Pizza()
pizza = QuesoExtra(pizza)
pizza = Pepperoni(pizza)

print(pizza.descripcion(), "-> $", pizza.costo())