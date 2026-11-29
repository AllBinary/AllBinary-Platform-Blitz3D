; jpackage org.allbinary.input.gyro
; jclass GyroSensorUpdateProcessor extends Processor
Global GyroSensorUpdateProcessor__sinit% = 0
Function GyroSensorUpdateProcessor__clinit%()
    If (GyroSensorUpdateProcessor__sinit <> 0) Then
        Return 0
    EndIf
    GyroSensorUpdateProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function GyroSensorUpdateProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function GyroSensorUpdateProcessor__init_0%(this%)
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GyroSensorUpdateProcessor__initFields(this)
    Return 0
End Function
Function GyroSensorUpdateProcessor__new_0%()
    Local this%
    GyroSensorUpdateProcessor__clinit()
    this = jnew(jcid_GyroSensorUpdateProcessor, jsize_GyroSensorUpdateProcessor)
    GyroSensorUpdateProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GyroSensorUpdateProcessor__m_process_0%(this%)
    Return 0
    Return 0
End Function

