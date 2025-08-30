class Pago:
    def pagar(self, monto): pass

class PagoTarjeta(Pago):
    def pagar(self, monto):
        print(f"Pago de ${monto} con TARJETA realizado.")

class CriptoAPI:
    def enviar(self, cantidad):
        print(f"Pago de {cantidad} USDT con CRIPTOMONEDA realizado.")

class PagoCriptoAdapter(Pago):
    def __init__(self, cripto_api):
        self.cripto_api = cripto_api
    def pagar(self, monto):
        self.cripto_api.enviar(monto)

pago1 = PagoTarjeta()
pago2 = PagoCriptoAdapter(CriptoAPI())

pago1.pagar(100)
pago2.pagar(50)