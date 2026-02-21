import pandas as pd
import numpy as np

df = pd.DataFrame({
    'Movie': ['A', 'B', 'A', 'C', 'C', 'C', 'B'],
    'Genre': ['Action', 'Comedy', 'Action', 'Drama', 'Drama', 'Drama', 'Comedy'],
    'Rating': [8.5, 7.2, 8.0, 6.5, 7.0, 6.8, 7.8],
    'Votes': [1200, 900, 800, 1500, 1100, 1300, 950]
})

mean_rating=df.groupby("Genre",as_index=False)["Votes"].max()
mean_rating.rename(columns={"Votes":"max_votes"},inplace=True)
mean_rating=mean_rating[["Genre","max_votes"]]
print(mean_rating)

df["Weighted_Rating"]=df["Rating"]*(df["Votes"]/df["Votes"].mean())

df["Weighted_Rating"]=np.round(df["Weighted_Rating"],2)
print(df)
