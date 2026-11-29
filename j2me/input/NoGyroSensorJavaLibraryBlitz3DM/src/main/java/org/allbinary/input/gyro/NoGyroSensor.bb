; jpackage org.allbinary.input.gyro
; jclass NoGyroSensor extends AllBinaryOrientationSensor implements AllBinarySensorListener
Global NoGyroSensor__sinit% = 0
Function NoGyroSensor__clinit%()
    If (NoGyroSensor__sinit <> 0) Then
        Return 0
    EndIf
    NoGyroSensor__sinit = 1
    AllBinaryOrientationSensor__clinit()
    Return 0
    Return 0
End Function
Function NoGyroSensor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoGyroSensor__init_0%(this%)
    AllBinaryOrientationSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoGyroSensor__initFields(this)
    jm_putF_3__hSOS(NoGyroSensor__uget_logUtil(this), jgetf_START(NoGyroSensor__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(NoGyroSensor__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoGyroSensor__new_0%()
    Local this%
    NoGyroSensor__clinit()
    this = jnew(jcid_NoGyroSensor, jsize_NoGyroSensor)
    NoGyroSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoGyroSensor__m_getOrientation_0%(this%)
    Return Orientation__sget_NONE()
    Return 0
    Return 0
End Function
Function NoGyroSensor__m_onSensorChange_0%(this%)
    Return 0
    Return 0
End Function

