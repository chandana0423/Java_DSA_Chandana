package com.oops;

public class AudioPlayer implements Playable{
	String songName;
	int duration;
	String status;
	AudioPlayer(String songName,int duration)
	{
		this.songName=songName;
		this.duration=duration;
		this.status="Stopped";
	}
	
	
	

	
	
	
	
	public void play()
	{
		if(status.equals("Stopped"))
		{
			System.out.println("playing song "+songName);
		     status="playing";
	    }
		else if(status.equals("paused"))
			{
				System.out.println("resuming song "+songName);
				status="playing";
			}
		else {
			System.out.println("Already song playing"+songName);		
		}
    }
	
	
	
	
	
	public void pause()
	{
		if(status.equals("playing"))
		{
			
		}
	}
	
	
	
	
	public void stop()
	{
		if(!status.equals("Stopped"))
				{
					System.out.println("stopped:"+songName);
					status="Stopped";
				}
				else {
					System.out.println("Already Stopped");
				}
	}
}
