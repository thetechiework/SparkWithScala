package org.example

import org.apache.spark.sql.types.{DataTypes, StructField, StructType}
import org.apache.spark.sql.{Row, SparkSession}

import scala.jdk.CollectionConverters._
/*
  1. empty
  2. range
  3. Scala Seq
  4. rowRDD with Schema
  5. Java ROW list with Schema
  6. External Files(.csv, .json, .parquet, .avro etc.)
  7. From spark table
  8. From Hive table
  9. From Jdbc table
  10. From Kafka
 */
class DataFrameCreation(spark: SparkSession) {
  def creteEmptyDF(): Unit = {
    val emptyDF = spark.emptyDataFrame
    emptyDF.show()
  }

  def dfUsingRange(): Unit = {
    val df = spark.range(1, 20, 3)
    df.show()
  }

  def dfUsingSequence(): Unit = {
    val seq1 = Seq(1, 2, 3, 4, 5)
    val seq2 = Seq((1, "Durgesh"), (2, "Ankit"))

    import spark.implicits._
    seq1.toDF().show()
    seq2.toDF("id", "Name").show()
  }

  def dfFromRDDWithSchema(): Unit = {
    val row1 = Row(1, "Durgesh")
    val row2 = Row(2, "Ankit")
    val seq1 = Seq(row1, row2)
    val rdd = spark.sparkContext.parallelize(seq1)

    val schema: StructType = StructType(Seq(
      StructField("id", DataTypes.IntegerType, nullable = true),
      StructField("name", DataTypes.StringType, nullable = true)
    ))

    spark.createDataFrame(rdd,schema).show()
  }

  def dfFromRowWithSchema(): Unit = {
    val row1 = Row(1, "Durgesh")
    val row2 = Row(2, "Ankit")
    val seq1 = Seq(row1, row2)
    //val rdd = spark.sparkContext.parallelize(seq1)

    val schema: StructType = StructType(Seq(
      StructField("id", DataTypes.IntegerType, nullable = true),
      StructField("name", DataTypes.StringType, nullable = true)
    ))

    spark.createDataFrame(seq1.asJava, schema).show()
  }
}
