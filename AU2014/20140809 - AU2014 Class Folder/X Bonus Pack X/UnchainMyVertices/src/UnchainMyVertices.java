import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

import javax.swing.ImageIcon;

/**
 * Author: Florian Neumayr
 *
 */
public class UnchainMyVertices extends Frame
{
	static final long serialVersionUID = 1L;
	static Toolkit tk = Toolkit.getDefaultToolkit();
	static UnchainMyVertices wnd = new UnchainMyVertices();
	static TextField loadOBJ = new TextField();
	static TextField loadMAP = new TextField();
	static TextField savePTS = new TextField();
	static TextField loadGround = new TextField();
	static TextField loadFlower = new TextField();
	static Button pathOBJ = new Button("load OBJ");
	static Button pathMAP = new Button("load MAP");
	static Button pathPTS = new Button("save PTS");
	static Button convert = new Button("convert");
	static Button pathGround = new Button("Ground");
	static Button pathFlower = new Button("Flower");
	static Checkbox monoColor = new Checkbox("Monochrome Version");
	static Checkbox rainbow = new Checkbox("Rainbow Version");
	static Checkbox mapColored = new Checkbox("Map Colored Version");
	static TextArea textProgress = new TextArea();

	public UnchainMyVertices()
	{
		addWindowListener(new MyWindowAdapter());
	}
	
	public static void main(String[] args)
	{
		Dimension screen = tk.getScreenSize();
		int sh = (int) screen.getHeight();
		int sw = (int) screen.getWidth();
		wnd.setLocation((sw/2)-265,(sh/2)-125);
		wnd.setSize(530,450);
		wnd.setName("MainWindow");
		wnd.setTitle("UnchainMyVertices OBJ to PTS converter by Florian Neumayr");
		wnd.setResizable(true);
		wnd.setVisible(true);
		Font f = new Font("Verdana",Font.PLAIN,16);
		wnd.setFont(f);
		wnd.setBackground(Color.white);
		
		loadOBJ.setSize(300, 25);
		loadOBJ.setLocation(25, 40);
		loadOBJ.setName("LoadOBJ");
		loadOBJ.setText("Select OBJ file ...");
		loadOBJ.setVisible(true);
		
		loadMAP.setSize(300, 25);
		loadMAP.setLocation(25, 65);
		loadMAP.setName("LoadMAP");
		loadMAP.setText("Select MAP file ...");
		loadMAP.setVisible(true);

		savePTS.setSize(300, 25);
		savePTS.setLocation(25, 90);
		savePTS.setName("SavePTS");
		savePTS.setText("Select PTS output path ...");
		savePTS.setVisible(true);
		
		pathOBJ.setSize(100,25);
		pathOBJ.setLocation(400,40);
		pathOBJ.setName("PathOBJ");
		pathOBJ.setVisible(true);
		pathOBJ.addActionListener ( new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//connect to system, grab path
					
					FileDialog fd = new FileDialog(wnd, "Please choose the OBJ file to load.", FileDialog.LOAD);
					fd.setDirectory("$home");
					fd.setFile("*.obj");
					fd.setVisible(true);
					String objfile = fd.getDirectory() + fd.getFile();
					if (objfile == fd.getDirectory())
					{
						//System.out.println("You cancelled the choice.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You cancelled the choice.");
					}
					else
					{
						//System.out.println("You chose " + objfile + " to convert.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You chose " + objfile + " to convert.");
					}
					loadOBJ.setText(objfile);
				}
		   });

		pathMAP.setSize(100,25);
		pathMAP.setLocation(400,65);
		pathMAP.setName("PathMap");
		pathMAP.setVisible(true);
		pathMAP.addActionListener ( new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//connect to system, grab path
					
					FileDialog fd = new FileDialog(wnd, "Please choose the MAP file to load.", FileDialog.LOAD);
					fd.setDirectory("$home");
					fd.setFile("*.*");
					fd.setVisible(true);
					String mapfile = fd.getDirectory() + fd.getFile();
					if (mapfile == fd.getDirectory())
					{
						//System.out.println("You cancelled the choice.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You cancelled the choice.");
					}
					else
					{
						//System.out.println("You chose " + mapfile + " to read from.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You chose " + mapfile + " to read from.");
					}
					loadMAP.setText(mapfile);
				}
		   });

		pathPTS.setSize(100,25);
		pathPTS.setLocation(400,90);
		pathPTS.setName("PathPTS");
		pathPTS.setVisible(true);
		pathPTS.addActionListener ( new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//connect to system, grab path
					
					FileDialog fd = new FileDialog(wnd, "Please choose a name to save the PTS file.", FileDialog.SAVE);
					fd.setDirectory("$home");
					fd.setFile("*.pts");
					fd.setVisible(true);
					String ptsfile = fd.getDirectory() + fd.getFile();
					if (ptsfile == fd.getDirectory())
					{
						//System.out.println("You cancelled the choice.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You cancelled the choice.");
					}
					else
					{
						//System.out.println("You chose " + ptsfile + " as file to save.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You chose " + ptsfile + " as file to save.");
					}
					savePTS.setText(ptsfile);
				}
		   });

		monoColor.setSize(350,25);
		monoColor.setLocation(25,125);
		monoColor.setName("Monochrome"); //Create Monochrome Version
		monoColor.setVisible(true);
		
		Button red = new Button("red");
		red.setSize(75,25);
		red.setLocation(25,150);
		red.setName("Red");
		red.setBackground(Color.red);
		red.setVisible(true);
		red.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.red);
				}
		   });
		
		Button yellow = new Button("yellow");
		yellow.setSize(75,25);
		yellow.setLocation(100,150);
		yellow.setName("Yellow");
		yellow.setBackground(Color.yellow);
		yellow.setVisible(true);
		yellow.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.yellow);
				}
		   });
				
		Button green = new Button("green");
		green.setSize(75,25);
		green.setLocation(175,150);
		green.setName("Green");
		green.setBackground(Color.green);
		green.setVisible(true);
		green.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.green);
				}
		   });
		
		Button blue = new Button("blue");
		blue.setSize(75,25);
		blue.setLocation(250,150);
		blue.setName("Blue");
		blue.setBackground(Color.blue);
		blue.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.blue);
				}
		   });
		
		Button magenta = new Button("magenta");
		magenta.setSize(75,25);
		magenta.setLocation(325,150);
		magenta.setName("Magenta");
		magenta.setBackground(Color.magenta);
		magenta.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.magenta);
				}
		   });
		
		Button white = new Button("black");
		white.setSize(100,25);
		white.setLocation(400,150);
		white.setName("White");
		white.setBackground(Color.white);
		white.addActionListener(new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					wnd.setBackground(Color.white);
				}
		   });

		rainbow.setSize(350,25);
		rainbow.setLocation(25,175);
		rainbow.setName("RainbowColored"); //Create Rainbow Version
		rainbow.setVisible(true);
		
		final TextField rainbowSpecs = new TextField();
		rainbowSpecs.setSize(100, 25);
		rainbowSpecs.setLocation(400, 175);
		rainbowSpecs.setName("RainbowSpecs");
		rainbowSpecs.setText("0-255,0-255,0-255");
		rainbowSpecs.setVisible(true);
		
		mapColored.setSize(350,25);
		mapColored.setLocation(25,200);
		mapColored.setName("MapColored"); //Create Map Colored Version
		mapColored.setVisible(true);

		convert.setSize(100,25);
		convert.setLocation(400,200);
		convert.setName("Convert");
		convert.setVisible(true);
		convert.addActionListener (new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//ONLY CONVERT
					if (monoColor.getState() == true)
					{
						BufferedWriter bw = null;
						try
						{
							bw = new BufferedWriter(new FileWriter(savePTS.getText()));

							try(BufferedReader br = new BufferedReader(new FileReader(loadOBJ.getText())))
							{
								String colorTouch = "";
								if(wnd.getBackground() == Color.red) colorTouch = "128 255 0 0";
								if(wnd.getBackground() == Color.yellow) colorTouch = "128 255 255 0";
								if(wnd.getBackground() == Color.green) colorTouch = "128 0 255 0";
								if(wnd.getBackground() == Color.blue) colorTouch = "128 0 0 255";
								if(wnd.getBackground() == Color.magenta) colorTouch = "128 255 0 255";
								if(wnd.getBackground() == Color.white) colorTouch = "128 0 0 0";
								
								for(String line; (line = br.readLine()) != null; )
								{
									for (int i = -1; (i = line.indexOf("v ", i + 1)) != -1; )
									{
										if (i == 0)
										{
											line = line.substring(2, line.length());
											line = line + " " + colorTouch + "\n";
											//System.out.print(line);
											textProgress.setText("");
											textProgress.setCaretPosition(0);
											textProgress.setText(line);
											bw.write(line);
										}
									}
								}
								br.close();
								//Catch reader
							} catch (IOException e)
							{
								//System.out.println("OBJ file not found.\n" + e);
								textProgress.setCaretPosition(0);
								textProgress.setText("OBJ file not found.\n" + e);
							}
	    			
						}
						//Catch writer
						catch (IOException e)
						{
							//System.out.println("Could not write file.\n" + e);
							textProgress.setCaretPosition(0);
							textProgress.setText("Could not write file.\n" + e);
						}
						finally
						{
							try
							{
								if (bw != null)
									bw.close( );
							}
							catch (IOException e)
							{
								//System.out.println("Could not close file.\n" + e);
								textProgress.setCaretPosition(0);
								textProgress.setText("Could not close file.\n" + e);
							}
						}
					}
					
					//ADD RAINBOW COLOR
					if (rainbow.getState() == true)
					{
						BufferedWriter bwrb = null;
						try
						{
							bwrb = new BufferedWriter(new FileWriter(savePTS.getText() + "_RainbowVersion.pts"));

							try(BufferedReader br = new BufferedReader(new FileReader(loadOBJ.getText())))
							{
								String readRSpecs = rainbowSpecs.getText();
								String rgb[] = readRSpecs.split(",");
								String r[] = rgb[0].split("-");
								String g[] = rgb[1].split("-");
								String b[] = rgb[2].split("-");
								for(String line; (line = br.readLine()) != null; )
								{
									for (int i = -1; (i = line.indexOf("v ", i + 1)) != -1; )
									{
										if (i == 0)
										{
											line = line.substring(2, line.length());
											int dither = 0 + (int)(Math.random()*255);
											int red = Integer.parseInt(r[0]) + (int)(Math.random()*Integer.parseInt(r[1]));
											int green = Integer.parseInt(g[0]) + (int)(Math.random()*Integer.parseInt(g[1]));
											int blue = Integer.parseInt(b[0]) + (int)(Math.random()*Integer.parseInt(b[1]));
											line = line + " " + dither + " " + red + " " + green + " " + blue + "\n";
											//System.out.print(line);
											textProgress.setText("");
											textProgress.setCaretPosition(0);
											textProgress.setText(line);
											bwrb.write(line);
										}
									}
								}
								br.close();
								//Catch reader
							} catch (IOException e)
							{
								//System.out.println("OBJ file for RainbowVersion not found.\n" + e);
								textProgress.setCaretPosition(0);
								textProgress.setText("OBJ file for RainbowVersion not found.\n" + e);
							}
	    			
						}
						//Catch writer
						catch (IOException e)
						{
							//System.out.println("Could not write RainbowVersion file.\n" + e);
							textProgress.setCaretPosition(0);
							textProgress.setText("Could not write RainbowVersion file.\n" + e);
						}
						finally
						{
							try
							{
								if (bwrb != null)
									bwrb.close( );
							}
							catch (IOException e)
							{
								//System.out.println("Could not close RainbowVersion file.\n" + e);
								textProgress.setCaretPosition(0);
								textProgress.setText("Could not close RainbowVersion file.\n" + e);
							}
						}
					}
					
					//ADD COLOR USING ASSIGNED MAP FILE
					int geometryVertex = 0;
					int textureVertexA = 0;
					int textureVertexB = 0;
					int polyFaceA = 0;
					int polyFaceB = 0;
										
					if (mapColored.getState() == true)
					{
						try(BufferedReader br = new BufferedReader(new FileReader(loadOBJ.getText())))
						{
							for(String line; (line = br.readLine()) != null; )
							{
								for (int i = -1; (i = line.indexOf("v ", i + 1)) != -1; )
								{
									if (i == 0)
									{
										geometryVertex++;
									}
								}
								for (int i = -1; (i = line.indexOf("vt ", i + 1)) != -1; )
								{
									if (i == 0)
									{
										textureVertexA++;
										line = line.substring(3, line.length());
										String[] tV = line.split(" ");
										int tVB = tV.length;
										if (textureVertexB < tVB) textureVertexB = tVB;
									}
								}
								for (int i = -1; (i = line.indexOf("f ", i + 1)) != -1; )
								{
									if (i == 0)
									{
										line = line.substring(2, line.length());
										String[] pF = line.split(" ");
										String[] pFsub = pF[0].split("/");
										int pFA = Integer.parseInt(pFsub[0]);
										int pFB = pFsub.length;
										if (polyFaceA < pFA) polyFaceA = pFA;
										if (polyFaceB < pFB) polyFaceB = pFB;
									}
								}
							}
							br.close();
							//System.out.println("geometryVertex: " + geometryVertex);
							textProgress.setCaretPosition(0);
							textProgress.setText("geometryVertex: " + geometryVertex);
							//System.out.println("textureVertex: " + textureVertexA + " " + textureVertexB);
							textProgress.setCaretPosition(0);
							textProgress.setText("textureVertex: " + textureVertexA + " " + textureVertexB);
							//System.out.println("polyFace: " + polyFaceA + " " + polyFaceB);
							textProgress.setCaretPosition(0);
							textProgress.setText("polyFace: " + polyFaceA + " " + polyFaceB);
						//Catch reader
						} catch (IOException e)
						{
							//System.out.println("OBJ file for MapColoredVersion indexing not found.\n" + e);
							textProgress.setCaretPosition(0);
							textProgress.setText("OBJ file for MapColoredVersion indexing not found.\n" + e);
						}
						
						//polyFaceA = geometryVertex;
						String[] geometryArray = new String[geometryVertex];
						String[][] textureArray = new String[textureVertexA][textureVertexB-1]; // (-1) miss out on W from UVW mapping, consider UV only.
						String[][] polyArray = new String[polyFaceA][polyFaceB];

						int container = polyFaceA; //for delivering percentage

						geometryVertex = 0;
						textureVertexA = 0;
						//textureVertexB = 0; set when split
						polyFaceA = 0;
						//polyFaceB = 0; set when split
						
						try(BufferedReader br = new BufferedReader(new FileReader(loadOBJ.getText())))
						{
							for(String line; (line = br.readLine()) != null; )
							{
								for (int i = -1; (i = line.indexOf("v ", i + 1)) != -1; )
								{
									if (i == 0)
									{
										geometryArray[geometryVertex] = line.substring(2, line.length());
										geometryVertex++;
										//System.out.println(line);
									}
								}
								for (int j = -1; (j = line.indexOf("vt ", j + 1)) != -1; )
								{
									if (j == 0)
									{
										line = line.substring(3, line.length());
										String[] tAA = line.split(" ");
										for (textureVertexB = 0; textureVertexB < tAA.length-1; textureVertexB++) // (-1) miss out on W from UVW mapping, consider UV only.
										{
											textureArray[textureVertexA][textureVertexB] = tAA[textureVertexB];
										}
										textureVertexA++;
										//System.out.println(line);	
									}
								}
								for (int k = -1; (k = line.indexOf("f ", k + 1)) != -1; )
								{
									if (k == 0)
									{
										line = line.substring(2, line.length());
										String[] pAA = line.split(" ");
										
										for (int l = 0; l < pAA.length; l++)
										{
											String[] pAB = pAA[l].split("/");
											polyFaceA = Integer.parseInt(pAB[0]) - 1;//Writes the content back already sorted.
											for (polyFaceB = 0; polyFaceB < pAB.length; polyFaceB++)
											{
												polyArray[polyFaceA][polyFaceB] = pAB[polyFaceB];
											}
										}
										//System.out.println(line);
									}
								}
							}
							br.close();
						//Catch reader
						} catch (IOException e)
						{
							//System.out.println("OBJ file for Texture conversion not found.\n" + e);
							textProgress.setCaretPosition(0);
							textProgress.setText("OBJ file for Texture conversion not found.\n" + e);
						}
						
						//Get image here
						Image image = new ImageIcon(loadMAP.getText()).getImage();

						int iWidth = image.getWidth(wnd);
						int iHeight = image.getHeight(wnd);
						int progress = 0;
						
						BufferedWriter bwColoredPTS = null;
						
						try
						{
							bwColoredPTS = new BufferedWriter(new FileWriter(savePTS.getText() + "_MappedColor.pts"));
							
							for(polyFaceA = 0 ; polyFaceA < polyArray.length; polyFaceA++)
							{
								String output = "";
								//int dither = 0 + (int)(Math.random()*255); substituted through alpha value
								int gA = Integer.parseInt(polyArray[polyFaceA][0]) - 1; //First the Vertex
								int tA = Integer.parseInt(polyArray[polyFaceA][1]) - 1; //Second the Color - (Third might be the Normal).
								int xMap = (int) (iWidth * Float.parseFloat(textureArray[tA][0])); // =U Consider only UV map
								int yMap = (int) (iHeight * (1 - Float.parseFloat(textureArray[tA][1])));// =V Consider only UV map
								
								int[] pixels = new int[iWidth * iHeight]; //use pixel only for xyzrgb point clouds.
								PixelGrabber pg = new PixelGrabber(image, xMap, yMap, xMap, yMap, pixels, 0, iWidth);
								try
								{
								    pg.grabPixels();
								}
								catch (InterruptedException e)
								{
								    //System.err.println("Map Process Error: interrupted waiting for pixels!");
									textProgress.setCaretPosition(0);
								    textProgress.setText("Map Process Error: interrupted waiting for pixels!");
								    return;
								}
								if ((pg.getStatus() & ImageObserver.ABORT) != 0)
								{
								    //System.err.println("Map Process Error: image fetch aborted or errored");
									textProgress.setCaretPosition(0);
								    textProgress.setText("Map Process Error: image fetch aborted or errored");
								    return;
								} 
							    int alpha = (pixels[0] >> 24) & 0xff;
							    int red = (pixels[0] >> 16) & 0xff;
							    int green = (pixels[0] >> 8) & 0xff;
							    int blue = (pixels[0]) & 0xff;
								output = geometryArray[gA] + " " + alpha + " " + red + " " + green + " " + blue + "\n";
											
								//System.out.println("Progress: " + (progress*100/container) + " % @ " + output);
								textProgress.setText("");
								textProgress.setCaretPosition(0);
								textProgress.setText("Progress: " + (progress*100/container) + " % @ " + output);
								//textProgress.repaint();
								bwColoredPTS.write(output);
								progress++;
							}
						}
						//Catch PTS writer
						catch (IOException e)
						{
							//System.out.println("Could not write map colored PTS file.\n" + e);
							textProgress.setCaretPosition(0);
							textProgress.setText("Could not write map colored PTS file.\n" + e);
						}
						finally
						{
							try
							{
								if (bwColoredPTS != null)
									bwColoredPTS.close( );
							}
							catch (IOException e)
							{
								//System.out.println("Could not close map colored file.\n" + e);
								textProgress.setCaretPosition(0);
								textProgress.setText("Could not close map colored file.\n" + e);
							}
						}
					}//end IF clause
					//System.out.println("Conversion finished.");
					textProgress.setCaretPosition(0);
					textProgress.setText("Conversion finished.");
				}
		   });
		
		loadGround.setSize(300, 25);
		loadGround.setLocation(25, 270);
		loadGround.setName("LoadGround");
		loadGround.setText("FIRST select the Ground PTS file ...");
		loadGround.setVisible(true);
		
		loadFlower.setSize(300, 25);
		loadFlower.setLocation(25, 300);
		loadFlower.setName("LoadFlower");
		loadFlower.setText("SECOND select the Flower PTS file ...");
		loadFlower.setVisible(true);
		
		pathGround.setSize(100,25);
		pathGround.setLocation(400,270);
		pathGround.setName("PathGround");
		pathGround.setVisible(true);
		pathGround.addActionListener ( new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//connect to system, grab path
					FileDialog fd = new FileDialog(wnd, "Please choose FISRT the Ground PTS file to load.", FileDialog.LOAD);
					fd.setDirectory("$home");
					fd.setFile("*.pts");
					fd.setVisible(true);
					String groundfile = fd.getDirectory() + fd.getFile();
					if (groundfile == fd.getDirectory())
					{
						//System.out.println("You cancelled the choice.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You cancelled the choice.");
					}
					else
					{
						textProgress.setCaretPosition(0);
						textProgress.setText("You chose " + groundfile + " to read from.");
					}
					loadGround.setText(groundfile);
				}
		   });

		pathFlower.setSize(100,25);
		pathFlower.setLocation(400,300);
		pathFlower.setName("PathFlower");
		pathFlower.setVisible(true);
		pathFlower.addActionListener ( new ActionListener()
		   {
				public void actionPerformed(ActionEvent arg0)
				{
					//connect to system, grab path
					FileDialog fd = new FileDialog(wnd, "Then SECOND choose the Flower PTS file to plant.", FileDialog.LOAD);
					fd.setDirectory("$home");
					fd.setFile("*.pts");
					fd.setVisible(true);
					String flowerfile = fd.getDirectory() + fd.getFile();
					if (flowerfile == fd.getDirectory())
					{
						//System.out.println("You cancelled the choice.");
						textProgress.setCaretPosition(0);
						textProgress.setText("You cancelled the choice.");
					}
					else
					{
						textProgress.setCaretPosition(0);
						textProgress.setText("You chose " + flowerfile + " to read from.");
					}
					loadFlower.setText(flowerfile);
					
					int flowerCount = 0;
					try(BufferedReader br = new BufferedReader(new FileReader(flowerfile)))
					{
						for(@SuppressWarnings("unused") String line; (line = br.readLine()) != null; ) flowerCount++;
						br.close();
					//Catch reader
					} catch (IOException e)
					{
						textProgress.setCaretPosition(0);
						textProgress.setText("Flower PTS file for planting not found.\n" + e);
					}
					String flower[] = new String[flowerCount];
					
					flowerCount = 0;
					try(BufferedReader br = new BufferedReader(new FileReader(flowerfile)))
					{
						for(String line; (line = br.readLine()) != null; )
						{
							flower[flowerCount] = line;
							flowerCount++;
						}
						br.close();
					//Catch reader
					} catch (IOException e)
					{
						textProgress.setCaretPosition(0);
						textProgress.setText("Flower PTS file for planting not found.\n" + e);
					}
					
					//Process Planting
					BufferedWriter bw = null;
					try
					{
						bw = new BufferedWriter(new FileWriter(flowerfile + "_PLANTED.pts"));

						try(BufferedReader br = new BufferedReader(new FileReader(loadGround.getText())))
						{
							for(String line; (line = br.readLine()) != null; )
							{
								String[] groundVertex = line.split(" ");
								float[] newOrigin = new float[groundVertex.length];
								for (int i = 0; i < groundVertex.length; i++) newOrigin[i] = Float.parseFloat(groundVertex[i]);
								
								for (int j = 0; j < flower.length; j ++)
								{
									String[] flowerVertex = flower[j].split(" ");
									float[] newFlower = new float[flowerVertex.length];
									for (int k = 0; k < flowerVertex.length; k++) newFlower[k] = Float.parseFloat(flowerVertex[k]);
									
									float X = newOrigin[0]+newFlower[0];
									float Y = newOrigin[1]+newFlower[1];
									float Z = newOrigin[2]+newFlower[2];
									
									String newFlowerVertex =  X + " " + Y + " " + Z + " "
									+ (int) newFlower[3] + " "
									+ (int) newFlower[4] + " "
									+ (int) newFlower[5] + " "
									+ (int) newFlower[6] + "\n";
									textProgress.setText("");
									textProgress.setCaretPosition(0);
									textProgress.setText(newFlowerVertex);
									bw.write(newFlowerVertex);
								}
							}
							br.close();
							textProgress.setText("");
							textProgress.setCaretPosition(0);
							textProgress.setText("Finished ... the files have been merged sucessfully.");
							//Catch reader
						} catch (IOException e)
						{
							textProgress.setCaretPosition(0);
							textProgress.setText("PTS Ground file not found.\n" + e);
						}
    			
					}
					//Catch writer
					catch (IOException e)
					{
						textProgress.setCaretPosition(0);
						textProgress.setText("Could not plant the flowers.\n" + e);
					}
					finally
					{
						try
						{
							if (bw != null)
								bw.close( );
						}
						catch (IOException e)
						{
							textProgress.setCaretPosition(0);
							textProgress.setText("Could not close file.\n" + e);
						}
					}
					
					
				}
		   });
		
		textProgress.setSize(473,100);
		textProgress.setLocation(25,330);
		textProgress.setName("ProgressWindow"); //Create Map Colored Version
		textProgress.isDoubleBuffered();
		textProgress.setEditable(false);
		textProgress.setVisible(true);
		
		//System.out.println("Created the window.");
		textProgress.setCaretPosition(0);
		textProgress.setText("Ready to convert.");

		wnd.add(loadOBJ);
		wnd.add(loadMAP);
		wnd.add(savePTS);
		wnd.add(pathOBJ);
		wnd.add(pathMAP);
		wnd.add(pathPTS);
		wnd.add(monoColor);
		wnd.add(red);
		wnd.add(yellow);
		wnd.add(green);
		wnd.add(blue);
		wnd.add(magenta);
		wnd.add(white);
		wnd.add(rainbow);
		wnd.add(rainbowSpecs);
		wnd.add(mapColored);		
		wnd.add(convert);
		wnd.add(loadGround);
		wnd.add(loadFlower);
		wnd.add(pathGround);
		wnd.add(pathFlower);
		wnd.add(textProgress);
	}

	class MyWindowAdapter extends WindowAdapter
	{
		public void windowClosing(WindowEvent we)
	    {
			textProgress.setCaretPosition(0);
			textProgress.setText("Good Bye!");
			System.exit(0);
	    }
	}
}

