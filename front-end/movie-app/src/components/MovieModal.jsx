import React from "react";
import Backdrop from "@mui/material/Backdrop";
import Box from "@mui/material/Box";
import Modal from "@mui/material/Modal";
import Fade from "@mui/material/Fade";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
const MovieModal = ({ open, handleClose, movie }) => {
  const style = {
    position: "absolute",
    top: "50%",
    left: "50%",
    transform: "translate(-50%, -50%)",
    width: 500,
    bgcolor: "background.paper",
    boxShadow: 24,
    p: 4,
    color: "black",
  };
  // console.log(movie)
  return (
    <Modal open={open} onClose={handleClose}>
      <Box sx={style}>
        <Typography variant="h5">{movie?.title}</Typography>

        <Typography sx={{ mt: 2 }}>
          Full plot : {movie?.fullplot ?? "not available"}
        </Typography>
        <Typography sx={{ mt: 2 }}>
          Cast : {movie?.cast?.join(", ") ?? "not available"}
        </Typography>

        <Typography sx={{ mt: 2 }}>
          Genres : {movie?.genres?.join(", ")}
        </Typography>

        <Typography sx={{ mt: 2 }}>
          Directors: {movie?.directors?.join(", ")}
        </Typography>

        <Typography sx={{ mt: 2 }}>
          Writers: {movie?.writers?.join(", ") ?? "N/A"}
        </Typography>

        <Typography sx={{ mt: 2 }}>
          Awards: {movie?.awards["wins"] ?? "N/A"}
          <br />
          Nominations : {movie?.awards["nominations"] ?? "N/A"}
        </Typography>

        <Button sx={{ mt: 3 }} variant="contained" onClick={handleClose}>
          Close
        </Button>
      </Box>
    </Modal>
  );
};
export default MovieModal;
