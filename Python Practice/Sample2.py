import numpy as np
import pandas as pd

df = pd.DataFrame({
    'Name': ['A', 'B', 'C', 'D', 'E', 'F'],
    'Maths': [88, 45, 67, 92, 81, 35],
    'Science': [90, 55, 60, 80, 85, 40],
    'English': [70, 60, 75, 85, 90, 45]
})
df["Average"]=df[["Maths","Science","English"]].mean(axis=1).round(2)
print(df)

df["Result"]=np.where(df["Average"]>=40,"Pass","Fail")
print(df)

df_sorting=df.sort_values(by="Average",ascending=False)
print(df_sorting)

