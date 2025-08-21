package org.example

import org.apache.spark.sql.SparkSession
import org.example.MySparkApplication.spark

class MySparkApplication {
  def helloWord(): Unit = {
    println(s"Hello ${MySparkApplication.name}!")
  }

  def entryPoint(): Unit = {
    val dataFrameCreation = new DataFrameCreation(spark)
    //dataFrameCreation.creteEmptyDF()
    //dataFrameCreation.dfUsingRange()
    //dataFrameCreation.dfUsingSequence()
    dataFrameCreation.dfFromRDDWithSchema()

  }
}

object MySparkApplication {
  def apply(): MySparkApplication = new MySparkApplication()

  val name = "Maa"
  val spark: SparkSession = SparkSession.builder().appName("MySparkApplication").master("local[*]").getOrCreate()

  def main(args: Array[String]): Unit = {
    val mySparkApplication = MySparkApplication()
    mySparkApplication.helloWord()
    mySparkApplication.entryPoint()

  }
}