document.addEventListener('DOMContentLoaded', function ()  {
    const deleteButtons = document.querySelectorAll('.btn-danger');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteTechnician)
    })
})

async function deleteTechnician(event) {
    const button = event.target.closest('button');
    const divElement = button.closest('.list-group-item');
    const technicianId = parseInt(divElement.id.replace('technician-', ''));
    if (isNaN(technicianId)) {
        console.error('Invalid Technician Id : ' + technicianId );
        return;
    }
    try {
        const response = await fetch(`/api/admin/delete-technician/${technicianId}`,
            {
                method: 'DELETE'
            });
        if (response.status === 204) {
            divElement.remove();
        } else  {
            console.error('Unable to delete Technician');
        }

    } catch (error) {
        console.error(error);
    }
}