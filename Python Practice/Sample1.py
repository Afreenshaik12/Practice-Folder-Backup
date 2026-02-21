import pandas as pd
import numpy as np

data = {
    'Name': ['Alice', 'Bob', 'Charlie', 'David', 'Ella', 'Frank'],
    'Department': ['HR', 'IT', 'IT', 'Finance', 'Finance', 'HR'],
    'Salary': [45000, 52000, 61000, 70000, 65000, 47000],
    'Experience': [2, 3, 5, 7, 6, 2]
}
df = pd.DataFrame(data)

avg_salary=df.groupby("Department",as_index=False)["Salary"].mean().round(2)
avg_salary.rename(columns={"Salary":"avg_salary"},inplace=True)
avg_salary=avg_salary[["Department","avg_salary"]]
print(avg_salary)

df["Level"]=np.where(df["Experience"]<3,"Beginner",np.where((df["Experience"]<=5) & (df["Experience"]>=3),"Intermediate","Advanced"))
print(df)

max_salary=df.groupby("Department",as_index=False)["Salary"].max()
max_salary.rename(columns={"Salary":"max_salary"},inplace=True)
max_salary=max_salary[["Department","max_salary"]]
print(max_salary)

df["salary_hike"]=np.where(df["Level"]=="Advanced",df["Salary"]+0.1*df["Salary"],df["Salary"])
print(df)
                        







                           




    
    

    
    
    

                         
                            
