package az.musviq.exam_6.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Builder
public class CriteriaStudentRequest {

    private int studentAge;
}
