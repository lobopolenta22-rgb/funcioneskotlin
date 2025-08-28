
    fun main(){
        imprimirNombre()
        println("Cantidad de elementos")
        var n:Int = readLine()!!.toInt()
        fibonacci(n)
        println("Valor para calcular el factorial")
        n=readLine()!!.toInt()
        var fac:Int = factorial(n)
        println("El factorial de ${n} es: ${fac}")
        println("Cantidad de elementos")
        var n3:Int = readLine()!!.toInt()
        var fib = fibonacciArray(n3)
        println(fib.joinToString(" - "))
    }
    fun imprimirNombre(){
        println("Mi nombre es: Cristian")
    }
    //declarar procedimient que recib un parametro
    fun fibonacci(n: Int){
        var sem1:Int = 0;
        var sem2:Int = 1;
        var sem3:Int = 1;
        for (i in 1..n){
            println("Serie[{$i}]: {$sem1}")
            var aux = sem1 + sem2
            sem1=sem2
            sem2=aux
        }
    }
    //fuancioon que recibe un parametro  y develve un valor entero
    // ralizar el factorial de un numero que develva
    fun factorial(n: Int): Int{
        var fac: Int=1;
        for (i in 1..n){
            fac = fac * i
        }
        return fac
        println("funcion con un parametro")
    }
    // devolver un arreglo con los n primeros elemetros de la serie de fibonaci con un array of
    fun fibonacciArray(n: Int): IntArray {
        var result: IntArray= IntArray(size=n)
        result[0]=0
        result[1]=1
        for (i in 2..n-1){
            result[i]=result[i-1]+result[i-2]
        }
        return result
    }

