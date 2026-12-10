/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jpaymentlib.model.service;

import java.math.BigDecimal;
import jsoftware.com.jblue.sys.SystemSession;
import jsoftware.com.jpaymentlib.model.dto.PaymentHeaderDTO;
import jsoftware.com.jpaymentlib.model.dto.wrp.PaymentWrapper;
import jsoftware.com.jpaymentlib.model.exp.PaymentException;
import jsoftware.com.jutil.db.JDBConnection;

/**
 *
 * @author juanp
 */
public class PaymentValidationService {

    public void validImports(JDBConnection connection, SystemSession ss, PaymentWrapper pw, int transaction_id) throws PaymentException {
        PaymentHeaderDTO header = pw.getHeader();
        boolean is_header_zero = header.getAmount_received().equals(BigDecimal.ZERO);
        if (is_header_zero) {
            throw new PaymentException(1, "MONTO RECIBIDO EN CEROS");
        }
        boolean is_header_negative = header.getAmount_received().compareTo(BigDecimal.ZERO) < 0;
        if (is_header_zero) {
            throw new PaymentException(1, "MONTO RECIBIDO NEGATIVO");
        }
        
    }
}
