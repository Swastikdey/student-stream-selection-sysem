package com.swastik.StreamSelectionSystem.service;

import com.swastik.StreamSelectionSystem.model.Marks;
import com.swastik.StreamSelectionSystem.model.Stream;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EligibilityService {
    public double calculatePercentage(List<Marks> marksList) {

        int total = 0;

        for (Marks mark : marksList) {
            total += mark.getMarks();
        }

        return (double) total / marksList.size();
    }

    public Stream getEligibleStream(List<Stream> streams,
                                    double percentage) {

        Stream eligible = null;

        for (Stream stream : streams) {

            if (percentage >= stream.getMinPercentage()) {

                if (eligible == null ||
                        stream.getMinPercentage() >
                                eligible.getMinPercentage()) {

                    eligible = stream;
                }
            }
        }

        return eligible;
    }
}
