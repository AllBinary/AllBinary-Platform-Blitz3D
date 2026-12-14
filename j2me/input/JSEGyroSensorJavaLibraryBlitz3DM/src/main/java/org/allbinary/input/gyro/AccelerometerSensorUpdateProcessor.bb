; jpackage org.allbinary.input.gyro
; jclass AccelerometerSensorUpdateProcessor extends Processor
Global AccelerometerSensorUpdateProcessor__sinit% = 0
Function AccelerometerSensorUpdateProcessor__clinit%()
    If (AccelerometerSensorUpdateProcessor__sinit <> 0) Then
        Return 0
    EndIf
    AccelerometerSensorUpdateProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function AccelerometerSensorUpdateProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AccelerometerSensorUpdateProcessor__init_0%(this%)
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AccelerometerSensorUpdateProcessor__initFields(this)
    Return 0
End Function
Function AccelerometerSensorUpdateProcessor__new_0%()
    Local this%
    AccelerometerSensorUpdateProcessor__clinit()
    this = jnew(jcid_AccelerometerSensorUpdateProcessor, jsize_AccelerometerSensorUpdateProcessor)
    AccelerometerSensorUpdateProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AccelerometerSensorUpdateProcessor__m_process_0%(this%)
    Local l_sensorFeatureFactory%
    l_sensorFeatureFactory = SensorFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0) Then
        jm_setCompleteMotionGestureInputEventListener_1__hO__xSingleKeyPressGameKeyFromMotionGestureEventListener(AccelerometerSensorFactory__s_getInstance_0(), SingleKeyPressGameKeyFromMotionGestureEventListener__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SIMULATED_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0) Then
        jm_setCompleteMotionGestureInputEventListener_1__hO__xSingleKeyPressGameKeyFromMotionGestureEventListener(AccelerometerSensorFactory__s_getInstance_0(), SingleKeyPressGameKeyFromMotionGestureEventListener__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_NO_ORIENTATION(l_sensorFeatureFactory)) <> 0) Then
        jm_setCompleteMotionGestureInputEventListener_1__hU(AccelerometerSensorFactory__s_getInstance_0(), NoCompleteMotionGestureInputEventListener__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_9be75a7549c25db7)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9be75a7549c25db7 "Sensor Feature Not Set"

