import pandas as pd
import numpy as np
df = pd.DataFrame({
    'Product': ['Laptop', 'Phone', 'Laptop', 'Tablet', 'Phone', 'Tablet'],
    'Region': ['East', 'East', 'West', 'West', 'South', 'South'],
    'Units_Sold': [50, 120, 80, 90, 150, 70],
    'Revenue': [50000, 60000, 80000, 45000, 70000, 35000]
})

maximum=df["Revenue"].max()
print(maximum)

df["Revenue_per_unit"]=(df["Revenue"]/df["Units_Sold"]).round(2)
print(df)

df["Revenue_per_unit"]=np.where(df["Revenue_per_unit"]<500,np.nan,df["Revenue_per_unit"])
print(df)

df_new=df.dropna(subset=["Revenue_per_unit"])
print(df_new)
