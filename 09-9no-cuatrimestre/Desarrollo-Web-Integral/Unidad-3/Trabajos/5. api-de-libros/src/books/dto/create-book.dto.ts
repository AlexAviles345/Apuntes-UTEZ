import { ApiProperty, ApiPropertyOptional } from '@nestjs/swagger'; // ← NUEVO
import { IsInt, IsString, MinLength } from 'class-validator';

export class CreateBookDto {
  @ApiProperty({ example: 'Cien años de soledad' }) // ← NUEVO
  @IsString()
  @MinLength(1)
  title!: string;

  @ApiProperty({ example: 'Historia de la familia Buendía...' }) // ← NUEVO
  @IsString()
  @MinLength(1)
  synopsis!: string;

  @ApiProperty({ example: 'Gabriel García Márquez' }) // ← NUEVO
  @IsString()
  @MinLength(1)
  author!: string;

  @ApiProperty({ example: 1967 }) // ← NUEVO
  @IsInt()
  publicationYear!: number;

  @ApiProperty({ example: 'Realismo mágico' }) // ← NUEVO
  @IsString()
  @MinLength(1)
  genre!: string;

  @ApiProperty({ example: 'Editorial Sudamericana' }) // ← NUEVO
  @IsString()
  @MinLength(1)
  publisher!: string;
}