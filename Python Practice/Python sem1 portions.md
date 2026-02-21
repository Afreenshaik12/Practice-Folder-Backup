Python sem1:

1.lambda function:

           =>sort(new=sorted(previous,key=lambda x:x\[1]))

           =>filter(new=list(filter(lambda x:x%2==0,numbers)

            =>map(new=list(map(lambda x:x\*\*2,numbers))

                (new\_dict=dict(map(lambda x:(x,x\*\*2),numbers))=>this creates a dictionary of type{x:x\*\*2}

2.how to create a table: f"{'Name':<12}{'GPA':<7}{'Age':<7}{'Major'}".

3.\*args\[always a tuple] , \*\*kwargs(input in dictionary form) meaning and usages

4.decorators

5.recursive functions

6.menu driven functions

7.stacks(LIFO) and queues(FIFO)

8.from functools import reduce :this basically takes two elements from the list at a time ans inally gives the sum of elements.(also includes lambda function in it)

result=reduce(lambda x,y:x+y,numbers)



note:while calculating recursive function(gcd) for different number same logic for both a>b and b>a the only thing is b>a has one extra step than a>b



9.re module talking about findall

10.zip element

11.in break the entire loop is stopped whereas in continue the loop of that number will stop ond will onto the next number or element in the loop.basically skips the element in the loop and continues the rest but break stops the entire loop and moves on to next code

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
**NumPy:**
reshape: always while changing the order that is from 1D=>2D we should always consider the order as the multiplies of the number of elements in the 1D array

ex:1,2,3,4,5,6(6 elements) so reshaped through (6,1)(1,6)(3,2)(2,3)
ex:\[1,2,3,4,5,6]=>arr.reshape(2,3)or (6,1)or vice versa
squeeze:reduces the shape of the matrix if it is uneccassary
Note:retrun as a function example :def replacing(value):
\&nbsp; 

np.squeeze
np.expand\_dimn(arr,axis=0/1)

item size return the byte where 1byte =8 bits(arr.itemsize)ex=int64=8 will be returned(np.item\_size)

np.zeros((3,4))

np.ones((3,4))

np.array().ndim=>return the dimension whether 2D or 1D etc

np.percentile(num,25)where 25,50,75

np.median(arr)

np.mean(arr)

np.sum(arr,axis=1) summs all the elements in a single row and returns it 

np.sum(arr,axis=0) sums elemenets in a column and returns it 

np.diag(arr)=>returns the eements in a trace of the array

np.dot(A,B) is more matrix multiplication where A and B are arrays reshapde into matrix



np.repeat(arr,2,axis=1)make sure u try both the values of axis has a lot difference

np.flip(arr) reverse the entire array

remember the question where two same array and then same and again two arrays.

in that case create an empty array and then insert the two array then repeat.

A\*B eleemnt whise multiplication

arr\[(condition)] will return all the elements which satisfy the condition given.

arr\[arr>10]=something this will replace the value in the array to the value assigned if the condition is true

arr\[np.lexsort((arr\[:,0],arr\[:,1]))=>this will sort the eements and in col 1 and if they repeat then it condiders col2

np.concatenate((a,b),axis=1)=>axis=1 then row wise and if axis=0 then column wise

np.nonzero(arr)=>returns the array which contains the indices of elements who are not zero.

np.trace(arr)=>returns the sum of all elements in the diogonal

np.min(arr,axis=0)=>min vaue in the entire column and max in the entire column

np.argmax(array)=>returns the index of the max value in the array

\&nbsp;          axis=1 =>row same

arr.fatten()=>flatterns the entire array and makes it into a simple one line array



" ".join(f"{x:.2f}" for x in something)->this will convert a into a.00 without changing it's data type into string 



np.nan     

df.dropna( )=>where if axis 1 given then it removes the column with nan value

if axis=0 then same haopens with row.

&nbsp;          

np.select=>do some research



np.where=>Do some research + nested if not where then manually create a list then add it to the dictionary np.where(condition,is\_true=?,if\_false=?)=>can be nested

np.round("Column_name",2)=>roundof the enitre table's values into 2 digits.




**Pandas:**
pd.Series
pd.DataFrame
df.drop( )

df.sort_value(by="columnanme",ascending=True/False).reset_index()
pd.concat([df1,df2],keys=["key1","Key2"])


df["level"]=df["column_name"].apply(function_call)=>this basically applies a condition to all the elemnets of a column and stores it in a new column called level



df.astype(object)=>dtype:object=>more like explicit type conversion

return['None' if x=='' else x for x in value]



pd.to_datetime()=>converts into proper DD-MM-YYYY(usually dd-0m-yyyy is not valid beacuse of the zero hence we rectify using this function.)



data["column_name"]=date.day_name()=>gives the day of the date



data["new_column_name"]=data["old_column_of_date"].dt.day.apply(lamda condition statement)



reset_index(drop=true)resets all the indexes of the data



df["Column Name"].mean()



df.fillna(condition,inplace=True)=>this is more like replace in strings but only replaces null with value after going through the condition..



df.groupby("Coloumn name")["Column_name2"].some_function_to_be_applied.

for column_name,group in something:=>this will give us the coloumn value and the group created based on grp value.

if want to change the existing column then use transform("function to be done example mean")

mean_df.rename(columns={'Duration': 'Average\_Duration'}, inplace=True)

df.set_index("column\_name")=>custamized column name


df[column name]=>return the table with the mentioned column alone



df.loc[]=>will give us the value based on the labelled value

df.iloc[]=>give the value stored in that position.



condition based retrival ex:df[df["Age"]>25]=>will show the table with value that satisfy the condition alone.



df.at[2,"salary"]=>will return the value stored 2nd row and the salary column.



df.apply(lambda x:x**2) will apply the condition to the entire table if valid.



df.dropna(subset=["column_nsme"])=>will drop the row where nan is stored in column_name.but have to create a new table for it  does not occur inplace.






**File handling:**

=>file1=open("file.txt","r")
=>with open("file.txt","r") as file1:
      write the functionin for loop or something
=>"afreen"+"\n"=a.strip()
=>a.strip()#to remove the \n while reading from readlines and give us the final results 

=>





drop

add

refer all the question in vitcolab































