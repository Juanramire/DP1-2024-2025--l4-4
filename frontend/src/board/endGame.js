export default function EndGame({ winner }) {
return (
<div className="winner">  <h1>El ganador es: {winner.username}</h1> </div>
);
}