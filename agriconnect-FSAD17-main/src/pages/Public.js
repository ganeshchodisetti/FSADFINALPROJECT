import React from "react";

function Public() {

  const programs = [
    {
      id: 1,
      title: "Support Local Farmers",
      description: "Encourage buying directly from farmers.",
      image: "https://images.unsplash.com/photo-1506806732259-39c2d0268443"
    },
    {
      id: 2,
      title: "Farm Visit Programs",
      description: "Organize educational visits to farms.",
      image: "https://images.unsplash.com/photo-1464226184884-fa280b87c399"
    },
    {
      id: 3,
      title: "Agriculture Awareness Campaign",
      description: "Promote the importance of farming in society.",
      image: "https://images.unsplash.com/photo-1500382017468-9049fed747ef"
    }
  ];

  return (
    <div style={styles.container}>
      <h2>🌍 Public Awareness Programs</h2>

      <div style={styles.cardContainer}>
        {programs.map((program) => (
          <div key={program.id} style={styles.card}>
            <img 
              src={program.image} 
              alt={program.title} 
              style={styles.image}
            />
            <h3>{program.title}</h3>
            <p>{program.description}</p>
          </div>
        ))}
      </div>
    </div>
  );
}

const styles = {
  container: {
    padding: "40px",
    textAlign: "center"
  },
  cardContainer: {
    display: "flex",
    justifyContent: "center",
    gap: "20px",
    flexWrap: "wrap",
    marginTop: "30px"
  },
  card: {
    width: "280px",
    background: "#fff8f0",
    padding: "15px",
    borderRadius: "10px",
    boxShadow: "0 4px 8px rgba(0,0,0,0.1)"
  },
  image: {
    width: "100%",
    height: "150px",
    objectFit: "cover",
    borderRadius: "8px"
  }
};

export default Public;