import { ApiPropertyOptional } from '@nestjs/swagger'; // ← NUEVO
import { IsInt, IsOptional, IsString, MinLength } from 'class-validator';

export class UpdateBookDto {
  @ApiPropertyOptional({ example: 'Cien años de soledad' }) // ← NUEVO
  @IsOptional()
  @IsString()
  @MinLength(1)
  title?: string;

  @ApiPropertyOptional({ example: 'Historia de la familia Buendía...' }) // ← NUEVO
  @IsOptional()
  @IsString()
  @MinLength(1)
  synopsis?: string;

  @ApiPropertyOptional({ example: 'Gabriel García Márquez' }) // ← NUEVO
  @IsOptional()
  @IsString()
  @MinLength(1)
  author?: string;

  @ApiPropertyOptional({ example: 1967 }) // ← NUEVO
  @IsOptional()
  @IsInt()
  publicationYear?: number;

  @ApiPropertyOptional({ example: 'Realismo mágico' }) // ← NUEVO
  @IsOptional()
  @IsString()
  @MinLength(1)
  genre?: string;

  @ApiPropertyOptional({ example: 'Editorial Sudamericana' }) // ← NUEVO
  @IsOptional()
  @IsString()
  @MinLength(1)
  publisher?: string;
}