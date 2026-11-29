; jpackage org.allbinary.input.gyro
; jclass SensorGameUpdateProcessor extends Object
; jfield SensorGameUpdateProcessor inputSensor
Global SensorGameUpdateProcessor__sinit% = 0
Function SensorGameUpdateProcessor__clinit%()
    If (SensorGameUpdateProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SensorGameUpdateProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SensorGameUpdateProcessor__initFields(this)
    Return 0
End Function
Function SensorGameUpdateProcessor__new_0%()
    Local this%
    SensorGameUpdateProcessor__clinit()
    this = jnew(jcid_SensorGameUpdateProcessor, jsize_SensorGameUpdateProcessor)
    SensorGameUpdateProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SensorGameUpdateProcessor__m_setInputSensor_1__pO%(this%, p_inputSensor%)
    Local l_inputSensor%
    l_inputSensor = p_inputSensor
    SensorGameUpdateProcessor__uset_inputSensor(this, l_inputSensor)
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__m_getInputSensor_0%(this%)
    Return SensorGameUpdateProcessor__uget_inputSensor(this)
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__m_process_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__m_sendNotifications_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__m_isAnySensor_0%(this%)
    If (SensorGameUpdateProcessor__uget_inputSensor(this) = NoAllBinarySensor__s_getInstance_0()) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function SensorGameUpdateProcessor__m_setNoSensors_0%(this%)
    jm_setCompleteMotionGestureInputEventListener_1__hU(GyroSensorFactory__s_getInstance_0(), NoCompleteMotionGestureInputEventListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCompleteMotionGestureInputEventListener_1__hU(AccelerometerSensorFactory__s_getInstance_0(), NoCompleteMotionGestureInputEventListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInputSensor_1__hU(this, NoAllBinarySensor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

