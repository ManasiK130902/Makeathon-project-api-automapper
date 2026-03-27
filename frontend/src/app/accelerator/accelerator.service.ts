import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AcceleratorService {
  private apiUrl = 'http://localhost:8080/api/accelerator';

  constructor(private http: HttpClient) {}

  parseJson(jsonSchema: string): Observable<any[]> {
    return this.http.post<any[]>(`${this.apiUrl}/parse`, {
      jsonSchema,
      componentType: 'BOTH'
    });
  }

  generateComponents(jsonSchema: string, componentName: string): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/generate`, {
      jsonSchema,
      componentType: componentName
    });
  }

  healthCheck(): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/health`);
  }
}
