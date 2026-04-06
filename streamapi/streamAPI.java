package streamapi;
/* StreamAPI is introduded in java 8
   StreamAPI contains  the classes for processing the objects
   StreamAPI is present in java.util.Stream

IOStreams are  different from StreamAPI
IOStreams are for performing read and write operations on a file
whereas StreamAPI is used to process the collection of objects\

Stream:
  A Stream is a sequence of objects
  A Stream supports various methods which can be used  to process
  the object  to produced the desired output

Streams help:
 to create efficient javacode
it uses lambda expressions
Stream can be created using:
stream()
of()

PipeLine
A pipeline in StreamAPI  is a sequence of stream operations
the operations like filter,map,Collections
StreamAPI suppourts two types of operations:
1.Intermediate Operations
2.Terminal Operations

Intermediate Operations allows us to transform or filter the objects before the final result is produced
These operations return another stream object as the result
These operations can be chained one after the other

Terminal Operations
Terminal Operations will start/trigger the execution of entire stream pipeline
They produce a result such as collection ,they donot return a stream
Examples
 collect,forEach,count,reduce,min,max,anyMatch,allMach



lazy evaluation(only when required) vs Eager (at the start)

lazy evaluation is used by intermediate operations like map,filter,sorted etc
These Operations are called lazy because they are  not executed immediately when the stream is created
They are just recorded to run later
.
Actual operation starts only when terminal operation like collect,forEach,count is invoked
They are called lazy because they just build a pipeline and delays the execution until needed


Eager evaluation
Terminal operations like collect,forEach will trigger the execution of all the intermediate operations
as soon as terminal operation is called,it immediately executes the intermediate functions/operations

thats why terminal operations are eager operations







*/