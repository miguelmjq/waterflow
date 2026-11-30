class Water{
	public static void main(String[] args) {
		Water w = new Water();
		int[][] map = {
				{100, 200, 200, 200, 200, 200, 200, 200, 200, 200}, 
				{200, 200, 200, 200, 200, 200, 200, 200, 200, 200},
				{200, 10, 200, 200, 200, 200, 200, 200, 200, 200},
				{200, 11, 10, 200, 200, 6, 85, 84, 83, 200},
				{200, 200, 14, 15, 59, 200, 86, 200, 82, 200},
				{200, 11, 12, 200, 200, 200, 87, 200, 81, 200},
				{200, 10, 200, 200, 90, 89, 88, 200, 200, 200},
				{200, 9, 8, 200, 200, 200, 200, 200, 200, 200},
				{200, 200, 7, 200, 200, 200, 200, 200, 200, 200},
				{200, 98, 6, 200, 200, 200, 200, 200, 200, 200}
			};

		System.out.println(w.canFlowOff(map, 4, 5));
	}
	boolean canFlowOff(int[][] map, int row, int col){
		int h = map[row][col];
		boolean flow = false;
		boolean u,d,l,r;
		u=row-1>=0;
		d=row+1<=map.length;
		l=col-1>=0;
		r=col+1<=map[0].length;
		if (!u||!d||!l||!r) {
			return true;
		}
		else {
			if (u&&map[row-1][col]<h) {
				System.out.println("u"+h);
				flow = canFlowOff(map,row-1,col);
			}
			if (d&&map[row+1][col]<h) {
				System.out.println("d"+h);
				flow = canFlowOff(map,row+1,col);
			}
			if (l&&map[row][col-1]<h) {
				System.out.println("l"+h);
				flow = canFlowOff(map,row,col-1);
			}
			if (r&&map[row][col+1]<h) {
				System.out.println("r"+h);
				flow = canFlowOff(map,row,col+1);
			}
		}
		return flow;
	}

}