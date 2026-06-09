package patterns.creational

interface Producto {
    fun descripcion(): String
}

abstract class Taller {
    fun prepararPedido(): String {
        val producto = crearProducto()
        return "Pedido preparado para ${producto.descripcion()}"
    }

    abstract fun crearProducto(): Producto
}

class ProductoLocal : Producto {
    override fun descripcion(): String = "producto local"
}

class TallerLocal : Taller() {
    override fun crearProducto(): Producto = ProductoLocal()
}


class FactoryMethodDemo {
    fun ejecutar(): String {
        return TallerLocal().prepararPedido()
    }
}
