package com.catagory.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "catogory")
@Data
@NoArgsConstructor
public class Category {


@Id
@GeneratedValue(strategy = GenerationType.AUTO) 
private Long id;

@Column(name = "name", nullable = false)
private String name;
   
@Column
private String image;

@Column(nullable = false)
private Long salonId;




}
