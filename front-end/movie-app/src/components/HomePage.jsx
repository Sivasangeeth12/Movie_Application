import React from 'react'
import Card from '@mui/material/Card';
import CardActions from '@mui/material/CardActions';
import CardContent from '@mui/material/CardContent';
import CardMedia from '@mui/material/CardMedia';
import Button from '@mui/material/Button';
import Typography from '@mui/material/Typography';
import TextField from '@mui/material/TextField';
import CardHeader from '@mui/material/CardHeader';


const HomePage = () => {
  return (
    <div>
        <Card sx={{ maxWidth: 345 }}>
        <CardContent>
             <TextField id="filled-basic" label="username" variant="filled" />
                <TextField id="filled-basic" label="password" variant="filled" />

      </CardContent>
      <CardActions>
        <Button size="small">Submit</Button>
      </CardActions>
    </Card>
    </div>
  )
}

export default HomePage