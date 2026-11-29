; jpackage org.allbinary.input.gyro
; jclass OrientationToGameKeyEvent extends Object
; jfield OrientationToGameKeyEvent allBinaryGyroSensor MIN
Global OrientationToGameKeyEvent__sinit% = 0
Function OrientationToGameKeyEvent__clinit%()
    If (OrientationToGameKeyEvent__sinit <> 0) Then
        Return 0
    EndIf
    OrientationToGameKeyEvent__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__initFields%(this%)
    OrientationToGameKeyEvent__uset_MIN(this, 15)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationToGameKeyEvent__initFields(this)
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_NO_ORIENTATION(SensorFeatureFactory__s_getInstance_0())) <> 0) Then
        OrientationToGameKeyEvent__uset_allBinaryGyroSensor(this, NoGyroSensor__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_3275868b37b42910)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__new_0%()
    Local this%
    OrientationToGameKeyEvent__clinit()
    this = jnew(jcid_OrientationToGameKeyEvent, jsize_OrientationToGameKeyEvent)
    OrientationToGameKeyEvent__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrientationToGameKeyEvent__m_setAllBinaryGyroSensor_1__pO%(this%, p_allBinaryGyroSensor%)
    Local l_allBinaryGyroSensor%
    l_allBinaryGyroSensor = p_allBinaryGyroSensor
    OrientationToGameKeyEvent__uset_allBinaryGyroSensor(this, l_allBinaryGyroSensor)
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__m_getAllBinaryGyroSensor_0%(this%)
    Return OrientationToGameKeyEvent__uget_allBinaryGyroSensor(this)
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__m_process_0%(this%)
    Return 0
    Return 0
End Function
Function OrientationToGameKeyEvent__m_updateGameKeyEvents_4__pOIII%(this%, p_orientation%, p_yaw%, p_pitch%, p_roll%)
    Local l_orientation%, l_yaw%, l_pitch%, l_roll%
    l_orientation = p_orientation
    l_yaw = p_yaw
    l_pitch = p_pitch
    l_roll = p_roll
    Return 0
    Return 0
End Function
; jstr jls_3275868b37b42910 "Not Such Feature"

