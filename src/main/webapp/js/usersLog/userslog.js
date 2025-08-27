/**
 * 
 */

$(document).ready(function() {
	$('.totwidget').each(function(){
		const widgetId = $(this).attr('id');
		createChart(widgetId, false);
	})
//	$('#fetch').on('click', function() {
//		requestDayAccess();
//	})
	$('#updateIntervalBtn').click(updateInterval);
	$('#updateBtn').click(update);
});

let dayChart;
let intervalChart;

function createChart(widgetId, reload){
	
	switch (widgetId) {
	case 'con_widget01':
		requestDayAccess();
		break;
	case 'con_widget03':
		requestInterval(widgetId);
		break;
	
	}
}

function requestInterval(widgetId) {
	const requestObj = {
		date: $('#date').val(),
		appCd: $('#appCd').val(),
		interval: $('#interval').val()
	};
	$.ajax({
		method: "GET",
		url: "/accessLog/interval",
		data: requestObj,
		dataType: "json",
		success: function(data) {
			console.log(data);
			drawIntervalChart(widgetId, data);
		}
	});
}

function drawIntervalChart(widgetId, data) {
	let chartObj = {};
	chartObj.title = { text: ''};
	chartObj.chart = { type: 'spline', backgroundColor: '#f7f8f9'};	// type "spline": data points 사이가 매끄럽게 꺾인 line series
	let widgetData = [{"name": "접속 건수", "data" :[]}];
	let category = [];
	for( let i in data ){
		widgetData[0].data.push(data[i].count);
		category.push(data[i].hour + "시" + (data[i].minute==0 ? "" : data[i].minute+"분") );
	}
	chartObj.series = widgetData;
	chartObj.xAxis = { 
			categories: category,
			title: {text: '시각'}
	};
	
	console.log(chartObj);
	$('#' + widgetId).append('<div id="' + widgetId + 'chart"></div>');
	let target = widgetId + "chart";
	intervalChart = Highcharts.chart(target, chartObj);
}

const update = async () => {
	updateDay();
	updateInterval();
}

// day 차트 업데이트 (데이터 요청 포함)
const updateDay = async () => {
	// parameter 가져오기
	appCd = $('#appCd').val();
	toDate = $('#date').val();
	
	if (!/^\d{8}$/.test(toDate)) {
		alert("Invalid date format. Use YYYYMMDD.")
		return;
	}
	
	try {
		const url = new URL('/accessLog/day', window.location.origin);
		url.searchParams.append('toDate', toDate);
		url.searchParams.append('appCd', appCd);
		
		const response = await fetch(url, {
			method: 'GET'
		});
		
		if (response.ok) {
			const responseData = await response.json();
			console.log(responseData);
			
			setCounts(responseData.counts);
			
			const dataList = responseData.dataList;
			const newData = dataList.map(item => item.count);
			const newCategories = dataList.map(item => formatToMonthDay(item.accessDate));
			console.log('newCategories: ', newCategories);
			
			dayChart.series[0].setData(newData, false);
			dayChart.xAxis[0].setCategories(newCategories, false);
			dayChart.redraw();
			
			console.log('Chart updated with new data and categories:', newData, newCategories);
			alert('Chart updated successfully!');
		}
		
	} catch (error) {
		console.error('Error: ', error);
		alert('An error occured while updating the chart.');
	}
	
}

// interval 차트 업데이트 (데이터 요청 포함)
const updateInterval = async () => {
	// parameter 가져오기
	const date = $('#date').val();
	const appCd = $('#appCd').val();
	const interval = $('#interval').val();
	
	if (!/^\d{8}$/.test(date)) {
		alert("Invalid date format. Use YYYYMMDD.")
		return;
	}
	
	try {
		const url = new URL('/accessLog/interval', window.location.origin);
		url.searchParams.append('date', date);
		url.searchParams.append('appCd', appCd);
		url.searchParams.append('interval', interval);
		
		const response = await fetch(url, {
			method: 'GET'
		});
		
		if (response.ok) {
			const responseData = await response.json();
			console.log(responseData);
			
			const newData = responseData.map(item => item.count);
			const newCategories = responseData.map(item => item.hour + "시" + (item.minute==0 ? "" : item.minute+"분"));
			
			intervalChart.series[0].setData(newData, false);
			intervalChart.xAxis[0].setCategories(newCategories, false);
			intervalChart.redraw();
			
			console.log('Chart updated with new data and categories:', newData, newCategories);
			alert('Chart updated successfully!');
		}
		
	} catch (error) {
		console.error('Error: ', error);
		alert('An error occured while updating the chart.');
	}
}

function requestDayAccess() {
	const requestObj = {
		appCd: $('#appCd').val(),
		toDate: $('#date').val()
//		fromDate: "20241005",
//		toDate: "20241104",
	}
	$.ajax({
		method: "GET",
		url: "/accessLog/day",
		data: requestObj,
		dataType: "json",
		success: function(data) {
			console.log(data);
			setCounts(data.counts);
			drawChart(data.dataList);
		}
	});
}

function setCounts(counts) {
	var todayRt = counts.todayCountRate.toFixed(1);
	var tomonRt = counts.tomonthCountRate.toFixed(1);
	
	if( todayRt == 0 ){
		todayRt = "-"
	}else if( todayRt < 0){
		todayRt = '<span class="iss_minus">↓'+todayRt*-1+'%</span>'
	}else if (todayRt > 0){
		todayRt = '<span class="iss_plus">↑'+todayRt+'%</span>'
	}

	if( tomonRt == 0 ){
		tomonRt = "-"
	}else if( tomonRt < 0){
		tomonRt = '<span class="iss_minus">↓'+tomonRt*-1+'%</span>'
	}else if (tomonRt > 0){
		tomonRt = '<span class="iss_plus">↑'+tomonRt+'%</span>'
	}
	
	$('#con_widget01_1').html(makeComma(counts.todayCount));
	$('#con_widget01_2').html(todayRt);
	$('#con_widget01_3').html(makeComma(counts.tomonthCount));
	$('#con_widget01_4').html(tomonRt);
	$('#con_widget01_5').html(makeComma(counts.totalCount));
}

function drawChart(data) {
	console.log(data);
	let chartObj = {
			title: {text: null}, 
			exporting: {enabled: false},
			legend : {enabled: false},
			tooltip: {enabled: false}
	};
	let widgetData = [{"name": "접속자 수", "data" :[]}];
	let category = [];

	for( let i in data ){
		category.push(formatToMonthDay(data[i].accessDate));
		widgetData[0].data.push(data[i].count);
	}

	let xMin = 0.49;
	if( widgetData[0].data.length == 1){
		category.unshift("");
		widgetData[0].data.unshift(0);
		xMin = 1;
	}

	let intv = "";
	if( category.length < 10 ){
		intv = 1;
	}else{
		intv = parseInt((category.length / 10)+1)
	}

	chartObj.chart = { type: 'spline', backgroundColor: '#f7f8f9'};
	chartObj.colors = ['#839bf6'];
	chartObj.series = widgetData;
	chartObj.xAxis = {
			categories: category,
			title: {text: '월/일'}
//				, lineColor:'#ccc'
//				, min: xMin
//				, max: widgetData[0].data.length-0.5
//				, tickInterval: intv
//				, showLastLabel: true
	}
	chartObj.chart.marginTop = 20;
	chartObj.chart.marginBottom = 40;
	chartObj.yAxis = {
			title: {text: null}, 
			lineWidth: 1, 
			allowDecimals: false,
			lineColor: "#ccc", 
			gridLineColor: "#f5f5f5", 
			endOnTick: false,
			labels: {formatter: function() {
				if (this.value > 9999) {
					return (this.value / 10000)+"만";
				}
				else if (this.value < 10000 && this.value > 999) {
					return (this.value / 1000)+"천";
				}
				else {
					return this.value;
				}
			},
			style: { color: "#000000" }
		}
	};
	chartObj.plotOptions = {
		spline: { marker: {enabled: false} }
	};

	chartObj.tooltip = {
			enabled: true,
			formatter: function(data){
				return this.x
				+ '<br/><span style="color:' + this.color + '">\u25CF </span><b>'
				+ this.series.name + " : </b>" + makeComma(this.y) +"건";
			}
		}


	/* chartObj.yAxis.title = { align: "high", offset: 0, text: "(단위: 건)", rotation: 0, y: -10, x: 0 }; */
/* 						chartObj.xAxis.labels = {
			type: "datetime",
			formatter: function() {
				return moment(this.value).format("MM/DD");
			},
			autoRotation: false,
	} */
	/*
	chartObj.xAxis.labels = {
			formatter: function() {
				if( this.value.length > 2){
					return this.value.replace(/\./g, "/").substring(5,10);
				}
			},
			autoRotation: false,
			style: { color: "#000000" }
	}
	*/

//	if( reload == false ){
//		$('#'+widgetId).append('<div id="' + widgetId + 'chart"></div>');
//	}
	$('#con_widget02').append('<div id="' + 'con_widget02chart"></div>');
	let target = "con_widget02chart";
	console.log(chartObj);
	dayChart = Highcharts.chart(target, chartObj);
}

function formatDate(dateString) {
	const year = dateString.slice(0, 4);
	const month = dateString.slice(4, 6);
	const day = dateString.slice(6, 8);
	
	return `${year}.${month}.${day}`;
}

function formatToMonthDay(dateString) {
	const month = dateString.slice(4, 6);
	const day = dateString.slice(6, 8);
	
	return `${month}/${day}`;
}

function makeComma(str) {
	var str = String(str);
	return str.replace(/(\d)(?=(?:\d{3})+(?!\d))/g, "$1,");
}