; jpackage org.allbinary.input
; jclass AllBinarySensorManager extends Object
; jfield AllBinarySensorManager logUtil commonStrings ORIENTATION_SENSOR_INPUT ORIENTATION_TYPE list
Global AllBinarySensorManager__sinit% = 0
Global AllBinarySensorManager__sv_instance% = 0
Function AllBinarySensorManager__sget_instance%()
    AllBinarySensorManager__clinit()
    Return AllBinarySensorManager__sv_instance
    Return 0
End Function
Function AllBinarySensorManager__sset_instance%(v%)
    AllBinarySensorManager__clinit()
    AllBinarySensorManager__sv_instance = v
    Return v
    Return 0
End Function
Function AllBinarySensorManager__clinit%()
    If (AllBinarySensorManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__sinit = 1
    Object__clinit()
    AllBinarySensorManager__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__initFields%(this%)
    AllBinarySensorManager__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_ORIENTATION_SENSOR_INPUT(this, jr_str(jls_65ef0be14383b047))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_ORIENTATION_TYPE(this, jr_str(jls_171591150385b8a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__s_getInstance_0%()
    AllBinarySensorManager__clinit()
    If (AllBinarySensorManager__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AllBinarySensorManager__sset_instance(AllBinarySensorManager__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AllBinarySensorManager__sget_instance()
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__init_0%(this%)
    Local jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__initFields(this)
    Repeat
        GyroSensorFactory__s_init_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        AccelerometerSensorFactory__s_init_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AllBinarySensorManager__uget_logUtil(this), jgetf_EXCEPTION(AllBinarySensorManager__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AllBinarySensorManager__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__new_0%()
    Local this%
    AllBinarySensorManager__clinit()
    this = jnew(jcid_AllBinarySensorManager, jsize_AllBinarySensorManager)
    AllBinarySensorManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinarySensorManager__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__m_getSensorNamesList_0%(this%)
    Return AllBinarySensorManager__uget_list(this)
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__m_shutdown_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_171591150385b8a9 "Orientation Type"
; jstr jls_65ef0be14383b047 "Orientation Sensor Input"

