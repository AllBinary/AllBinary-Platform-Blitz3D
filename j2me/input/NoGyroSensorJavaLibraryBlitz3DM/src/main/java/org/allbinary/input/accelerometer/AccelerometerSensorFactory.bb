; jpackage org.allbinary.input.accelerometer
; jclass AccelerometerSensorFactory extends Object
Global AccelerometerSensorFactory__sinit% = 0
Global AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor% = 0
Function AccelerometerSensorFactory__sget_allBinaryAccelerometerSensor%()
    AccelerometerSensorFactory__clinit()
    Return AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor
    Return 0
End Function
Function AccelerometerSensorFactory__sset_allBinaryAccelerometerSensor%(v%)
    AccelerometerSensorFactory__clinit()
    AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor = v
    Return v
    Return 0
End Function
Function AccelerometerSensorFactory__clinit%()
    If (AccelerometerSensorFactory__sinit <> 0) Then
        Return 0
    EndIf
    AccelerometerSensorFactory__sinit = 1
    Object__clinit()
    AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor = AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR()
    Return 0
    Return 0
End Function
Function AccelerometerSensorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AccelerometerSensorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AccelerometerSensorFactory__initFields(this)
    Return 0
End Function
Function AccelerometerSensorFactory__new_0%()
    Local this%
    AccelerometerSensorFactory__clinit()
    this = jnew(jcid_AccelerometerSensorFactory, jsize_AccelerometerSensorFactory)
    AccelerometerSensorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AccelerometerSensorFactory__s_init_0%()
    Local l_features%, l_sensorFeatureFactory%
    AccelerometerSensorFactory__clinit()
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sensorFeatureFactory = SensorFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_e75f29f53aadf8f8)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_SIMULATED_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_155195bb7a5be41a)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_NO_ORIENTATION(l_sensorFeatureFactory)) <> 0) Then
        AccelerometerSensorFactory__sset_allBinaryAccelerometerSensor(NoAccelerometerSensor__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_4d80085de6f4114f)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AccelerometerSensorFactory__s_getInstance_0%()
    AccelerometerSensorFactory__clinit()
    Return AccelerometerSensorFactory__sget_allBinaryAccelerometerSensor()
    Return 0
    Return 0
End Function
; jstr jls_155195bb7a5be41a "No Simulation Sensors"
; jstr jls_4d80085de6f4114f "Not Such SensorFeature"
; jstr jls_e75f29f53aadf8f8 "No Orientation Sensors"

