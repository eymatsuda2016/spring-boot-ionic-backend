package com.eymatsuda.cursomc.services.validation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.HandlerMapping;

import com.eymatsuda.cursomc.domain.Cliente;
import com.eymatsuda.cursomc.dto.ClienteDTO;
import com.eymatsuda.cursomc.repositories.ClienteRepository;
import com.eymatsuda.cursomc.resources.exception.FieldMessage;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ClienteUpdateValidator implements ConstraintValidator<ClienteUpdate, ClienteDTO> {
	
	@Autowired
	private ClienteRepository repo; 
	
	
	@Autowired
	private HttpServletRequest request;
	
	@Override
	public void initialize(ClienteUpdate ann) {
	}

	@Override
	public boolean isValid(ClienteDTO objDto, ConstraintValidatorContext context) {
		
		
		@SuppressWarnings("unchecked")
		Map<String, String> map = (Map<String, String>) request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
		 Integer uriId = Integer.parseInt (map.get("id"));
		
		List<FieldMessage> list = new ArrayList<>();
            
            Cliente aux = repo.findByEmail(objDto.getEmail());
            
            if(aux !=null && !aux.getId().equals(uriId)){
            	list.add(new FieldMessage("email","Este Email já foi Anteriomente Cadastrado"));
            }
		
		for (FieldMessage e : list) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate(e.getMessage()).addPropertyNode(e.getFieldName())
					.addConstraintViolation();
		}
		return list.isEmpty();
	}
}
