# Concurrency vs. parallelism


## __Concurrency__: 
### Term to mean that multiple tasks work simultaneously(at the same time), However,  ***it's not required for them to be physically executed at the same time***.


![img.png](img.png "By interleaving execution, even when running on a
single core, an application can do more than one task at once.
By switching back and forth between multiple tasks as required
(like redrawing the user interface and performing parts of a long-running calculation), it leverages concurrency." )
## Parallelism
### Refers to physically executing multiple tasks on physical hardware "multi cpu-cores"


![img_1.png](img_1.png "Parallelism means physically executing multiple
tasks simultaneously on multiple CPU cores. In this example,
long-running calculations happen in the background while the UI
is being rendered." )


![img_2.png](img_2.png)

Using suspending functions means that waiting
functions don’t block execution. They’re suspended instead and
make way for any other functions that might want to run in the
meantime, until they can continue executing.

