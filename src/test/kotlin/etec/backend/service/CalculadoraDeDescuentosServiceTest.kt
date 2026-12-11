
package etec.backend.service

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class CalculadoraDeDescuentosServiceTest : BehaviorSpec({

    val calculadora = CalculadoraDeDescuentosService()
    const val BLACK_FRIDAY="BLACK_FRIDAY"
    const val PRIMERA_COMPRA="PRIMERA_COMPRA"

    Given("la calculadora de descuentos") {

        When("se intenta aplicar un descuento a un monto negativo") {

            Then("debe lanzar la excepcion MontoMenorACeroException") {

                val excepcion = shouldThrow<MontoMenorACeroException> {
                    calculadora.aplicarDescuentosSegunUsuario(
                        userID = "123",
                        monto = -50.0
                    )
                }

                excepcion.message shouldBe "El monto debe ser mayor a cero"
            }
        }

        When("se intenta aplicar un descuento a un monto valido de 100.0") {

            Then("debe devolver 75.0") {

                val resultado = calculadora.aplicarDescuentosSegunUsuario(
                    userID = "123",
                    monto = 100.0
                )

                resultado shouldBe 75.0
            }
        }
    }

    data class Cupon( val nombre:String){
        fun calcularMontoDeLaCompra(monto:Double):Double0{
            return when(nombre){
                BLACK_FRIDAY ->
                    if (monto > 500.0){
                        monto * 0.70
                    }
                else {monto}
            }
                PRIMERA_COMPRA -> monto * 0.85

        }
    }
})
