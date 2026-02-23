import React, { useEffect, useState } from "react";
import axios from "axios";
import Card from "@mui/material/Card";
import CardActions from "@mui/material/CardActions";
import CardContent from "@mui/material/CardContent";
import CardMedia from "@mui/material/CardMedia";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
import TextField from "@mui/material/TextField";
import CardHeader from "@mui/material/CardHeader";
import Grid from "@mui/material/Grid";
import Box from "@mui/material/Box";
import MovieModal from "./MovieModal";
import NavigationBar from "./NavigationBar"
const Movies_To_User = () => {
    
  const [open, setOpen] = useState(false);
  const [selectedMovie, setSelectedMovie] = useState(null);
  const [movieData, setMovieData] = useState([]);
  useEffect(() => {
    axios.get("http://localhost:8080/moviesToDisplay").then((res) => {
      setMovieData(res.data);
    });
  }, []);

  const [searchTerm, setSearchTerm] = useState("");
  const filteredMovies = movieData
  .filter((movie) =>
    movie.title?.toLowerCase().includes(searchTerm.toLowerCase())
  )
  .sort((a, b) =>
    a.title.toLowerCase().indexOf(searchTerm.toLowerCase()) -
    b.title.toLowerCase().indexOf(searchTerm.toLowerCase())
  );
  return (
    <Box
      sx={{
        maxWidth: 1400,
        margin: "0 auto",
        padding: 4,
        color: "black",
      }}
    >
      <NavigationBar searchTerm={searchTerm} setSearchTerm={setSearchTerm}/>
      <Grid container spacing={4} alignItems="stretch">
        {filteredMovies.map((data) => (
          <Grid
            item
            xs={12}
            sm={6}
            md={3}
            key={data._id}
            sx={{ display: "flex" }}
          >
            <Card
              sx={{
                width: 350,
                height: 380,
                display: "flex",
                flexDirection: "column",
              }}
            >
              {/* TOP SECTION */}
              <CardContent sx={{ flexGrow: 1 }}>
                <Typography variant="h6" gutterBottom>
                  {data.title}
                </Typography>

                <Typography
                  variant="body2"
                  sx={{
                    overflow: "hidden",
                    textOverflow: "ellipsis",
                    display: "-webkit-box",
                    WebkitLineClamp: 4,
                    WebkitBoxOrient: "vertical",
                  }}
                >
                  {data.plot}
                </Typography>
                <br />
                <Typography
                  variant="body8"
                  fontSize={16}
                  sx={{
                    overflow: "hidden",
                    textOverflow: "ellipsis",
                    display: "-webkit-box",
                    WebkitLineClamp: 4,
                    WebkitBoxOrient: "vertical",
                  }}
                >
                  Directors : {data.directors?.join(", ") || "N/A"}
                </Typography>
              </CardContent>

              {/* MIDDLE SECTION (Details above button) */}
              <Box sx={{ px: 2 }}>

                 <Typography variant="body2">
                  Rated: {data?.rated ?? "N/A"}
                </Typography>

                <Typography variant="body2">
                  IMDb Rating: {data.imdb?.rating}
                </Typography>

                <Typography variant="body2">
                  Released:{" "}
                  {data?.released
                    ? new Date(data.released).toLocaleDateString()
                    : "Release date not available"}
                </Typography>
              </Box>

              {/* BOTTOM SECTION */}
              <CardActions sx={{ padding: 2 }}>
                <Button
                  onClick={() => {
                    setSelectedMovie(data);
                    setOpen(true);
                  }}
                  size="small"
                  variant="contained"
                  fullWidth
                >
                  View
                </Button>
              </CardActions>
            </Card>
          </Grid>
        ))}
      </Grid>
      <MovieModal
        movie={selectedMovie}
        open={open}
        handleClose={() => setOpen(false)}
      />
    </Box>
  );
};

export default Movies_To_User;
