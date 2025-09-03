package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.PersonDAO;
import com.w1954069.csa_cw_final.model.Person;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/persons")
public class PersonResource {

    // DAO object for interacting with Person data
    private PersonDAO personDAO = new PersonDAO();

    // HTTP GET method to retrieve all persons
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPersons() {
        // Get all persons from the DAO
        List<Person> persons = personDAO.getAllPersons();
        // If no persons are found, throw a NoDataException
        if (persons.isEmpty()) {
            throw new NoDataException("No data available for Person");
        }
        // Return the list of persons
        return Response.ok(persons).build();
    }

    // HTTP GET method to retrieve a person by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPerson(@PathParam("id") int id) {
        try {
            // Get the person by ID from the DAO
            Person person = personDAO.getPerson(id);
            // Return the person
            return Response.ok(person).build();
        } catch (IllegalArgumentException e) {
            // If the person is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Person", "Person not found with id: " + id);
        }
    }

    // HTTP POST method to add a new person
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addPerson(Person person) {
        // Check if the person object or its properties are null
        if (person == null || person.getName() == null || person.getContactInformation() == null || person.getAddress() == null) {
            // If any required data is missing, throw a BadRequestException
            throw new BadRequestException("Invalid person data");
        }
        // Add the person to the DAO
        personDAO.addPerson(person);
        // Return a success response
        return Response.status(Response.Status.CREATED)
                .entity("Person created successfully")
                .build();
    }

    // HTTP PUT method to update an existing person
    @PUT
    @Path("/{id}")
    public Response updatePerson(@PathParam("id") int id,
                                 @QueryParam("name") String name,
                                 @QueryParam("contactInformation") String contactInformation,
                                 @QueryParam("address") String address) {
        try {
            // Get the person by ID from the DAO
            Person person = personDAO.getPerson(id);
            // If the person is not found, throw an EntityNotFoundException
            if (person == null) {
                throw new EntityNotFoundException("Person", "Person not found with id: " + id);
            }

            // Update the person's properties if provided
            if (name != null) {
                person.setName(name);
            }

            if (contactInformation != null) {
                person.setContactInformation(contactInformation);
            }

            if (address != null) {
                person.setAddress(address);
            }

            // Update the person in the DAO
            personDAO.updatePerson(id, person);
            // Return a success response
            return Response.status(Response.Status.OK)
                    .entity("Person updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If the person is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Person", "Person not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete a person by ID
    @DELETE
    @Path("/{id}")
    public Response deletePerson(@PathParam("id") int id) {
        try {
            // Delete the person by ID from the DAO
            personDAO.deletePerson(id);
            // Return a success response
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Person deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If the person is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Person","Person not found with id: " + id);
        }
    }
}
