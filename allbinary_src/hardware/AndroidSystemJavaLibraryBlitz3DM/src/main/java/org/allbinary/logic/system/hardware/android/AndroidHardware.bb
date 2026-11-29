; jpackage org.allbinary.logic.system.hardware.android
; jclass AndroidHardware extends Object implements HardwareInterface
; jfield AndroidHardware logUtil commonStrings componentInterfaceVector PROC_BUS_INPUT_DIRECTORY DEVICES MINHARDWARE
Global AndroidHardware__sinit% = 0
Function AndroidHardware__clinit%()
    If (AndroidHardware__sinit <> 0) Then
        Return 0
    EndIf
    AndroidHardware__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidHardware__initFields%(this%)
    AndroidHardware__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__uset_componentInterfaceVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__uset_PROC_BUS_INPUT_DIRECTORY(this, jr_str(jls_35b51a46a31489e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__uset_DEVICES(this, jr_concat(AndroidHardware__uget_PROC_BUS_INPUT_DIRECTORY(this), jr_str(jls_07b86ffc266b39ef)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__uset_MINHARDWARE(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidHardware__init_0%(this%)
    Local l_size%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidHardware__initFields(this)
    jm_init_1__hS(this, AndroidHardware__uget_DEVICES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(AndroidHardware__uget_componentInterfaceVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size < AndroidHardware__uget_MINHARDWARE(this)) Then
        jthrow(Exception__new_1(jr_str(jls_87f3eb5d9920372a)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AndroidHardware__new_0%()
    Local this%
    AndroidHardware__clinit()
    this = jnew(jcid_AndroidHardware, jsize_AndroidHardware)
    AndroidHardware__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidHardware__m_init_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_lineNumberReader%, jt_0%, l_e%, jsave_N69939%
    l_filePath = p_filePath
    l_lineNumberReader = NullCloseable__sget_NULL_CLOSEABLE()
    Repeat
        l_lineNumberReader = jm_get_1__hS(this, l_filePath)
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
        jm_put_4__hSOSU(AndroidHardware__uget_logUtil(this), jr_concat(jr_str(jls_44fa317a6221cf25), jm_toString_0(this)), this, jgetf_INIT(AndroidHardware__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N69939 = jexc
    jexc = 0
    If (l_lineNumberReader <> 0) Then
        jm_close_0(l_lineNumberReader)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N69939
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidHardware__m_get_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_pciFile%, l_lineNumberReader%, l_nextLine%
    l_filePath = p_filePath
    AndroidHardware__uset_componentInterfaceVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pciFile = FileReader__new_1(l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lineNumberReader = LineNumberReader__new_1(l_pciFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AndroidHardware__uget_logUtil(this), jr_str(jls_c52e568769946b59), this, jgetf_CONSTRUCTOR(AndroidHardware__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextLine = jm_readLine_0(l_lineNumberReader)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_nextLine <> 0)
        l_nextLine = jm_readLine_0(l_lineNumberReader)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(AndroidHardware__uget_componentInterfaceVector(this), UnknownHardware__new_1(l_nextLine))
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_lineNumberReader
    Return 0
    Return 0
End Function
Function AndroidHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(AndroidHardware__uget_componentInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function AndroidHardware__m_toString_0%(this%)
    Local l_stringBuilder%, l_size%, l_index%, jfirst_N70873%, l_componentInterface%
    l_stringBuilder = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(AndroidHardware__uget_componentInterfaceVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70873 = 1
    Repeat
        If (Not jfirst_N70873) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70873 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_componentInterface = jm_get_1__hI(AndroidHardware__uget_componentInterfaceVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuilder, jm_toString_0(l_componentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuilder, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuilder)
    Return 0
    Return 0
End Function
Function AndroidHardware__m_compareTo_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return 1
    Return 0
    Return 0
End Function
Function AndroidHardware__m_difference_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_07b86ffc266b39ef "devices/"
; jstr jls_35b51a46a31489e0 "/proc/bus/input/"
; jstr jls_44fa317a6221cf25 "Hardware Data: "
; jstr jls_87f3eb5d9920372a "Not Enough Data For A Valid License On Linux"
; jstr jls_c52e568769946b59 "File Found"

