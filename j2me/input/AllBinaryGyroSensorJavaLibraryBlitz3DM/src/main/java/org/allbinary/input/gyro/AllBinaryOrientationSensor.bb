; jpackage org.allbinary.input.gyro
; jclass AllBinaryOrientationSensor extends AllBinarySensor
; jfield AllBinaryOrientationSensor sensorDataFloatArray listener
Global AllBinaryOrientationSensor__sinit% = 0
Global AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR% = 0
Function AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR%()
    AllBinaryOrientationSensor__clinit()
    Return AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR
    Return 0
End Function
Function AllBinaryOrientationSensor__sset_NULL_ALLBINARY_ORIENTATION_SENSOR%(v%)
    AllBinaryOrientationSensor__clinit()
    AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR = v
    Return v
    Return 0
End Function
Function AllBinaryOrientationSensor__clinit%()
    If (AllBinaryOrientationSensor__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryOrientationSensor__sinit = 1
    AllBinarySensor__clinit()
    AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR = AllBinaryOrientationSensor__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryOrientationSensor__initFields%(this%)
    AllBinaryOrientationSensor__uset_sensorDataFloatArray(this, PrimitiveFloatUtil__s_getArrayInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryOrientationSensor__uset_listener(this, NoCompleteMotionGestureInputEventListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryOrientationSensor__m_setCompleteMotionGestureInputEventListener_1__pO%(this%, p_completeMotionGestureInputEventListenerInterface%)
    Local l_completeMotionGestureInputEventListenerInterface%
    l_completeMotionGestureInputEventListenerInterface = p_completeMotionGestureInputEventListenerInterface
    AllBinaryOrientationSensor__uset_listener(this, l_completeMotionGestureInputEventListenerInterface)
    Return 0
    Return 0
End Function
Function AllBinaryOrientationSensor__init_0%(this%)
    AllBinarySensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryOrientationSensor__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryOrientationSensor__new_0%()
    Local this%
    AllBinaryOrientationSensor__clinit()
    this = jnew(jcid_AllBinaryOrientationSensor, jsize_AllBinaryOrientationSensor)
    AllBinaryOrientationSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryOrientationSensor__m_getOrientation_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AllBinaryOrientationSensor__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

