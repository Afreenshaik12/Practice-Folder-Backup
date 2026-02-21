import pandas as pd
import numpy as np

df = pd.DataFrame({
    'State': ['AP', 'KA', 'TN', 'KL', 'AP', 'KA', 'TN', 'KL'],
    'Date': ['2024-01-01','2024-01-01','2024-01-01','2024-01-01',
             '2024-01-02','2024-01-02','2024-01-02','2024-01-02'],
    'Cases': [100, 150, 120, np.nan, 130, 170, np.nan, 180]
})

df["Cases"]=df["Cases"].fillna(df.groupby("State")["Cases"].transform("mean").round(2),inplace=False)

total=df.groupby("State",as_index=False)["Cases"].sum()
total.rename(columns={"Cases":"Total_cases"},inplace=True)
total=total[["State","Total_cases"]]

df["Category"]=np.where(df["Cases"]<150,"Low",np.where((150<=df["Cases"])&(df["Cases"]<=170),"Moderate","High"))

print(df)
