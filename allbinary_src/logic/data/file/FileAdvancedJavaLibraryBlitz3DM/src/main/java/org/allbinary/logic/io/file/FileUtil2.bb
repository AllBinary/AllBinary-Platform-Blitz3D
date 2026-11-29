; jpackage org.allbinary.logic.io.file
; jclass FileUtil2 extends Object
; jfield FileUtil2 logUtil commonStrings streamUtil
Global FileUtil2__sinit% = 0
Global FileUtil2__sv_instance% = 0
Function FileUtil2__sget_instance%()
    FileUtil2__clinit()
    Return FileUtil2__sv_instance
    Return 0
End Function
Function FileUtil2__sset_instance%(v%)
    FileUtil2__clinit()
    FileUtil2__sv_instance = v
    Return v
    Return 0
End Function
Function FileUtil2__clinit%()
    If (FileUtil2__sinit <> 0) Then
        Return 0
    EndIf
    FileUtil2__sinit = 1
    Object__clinit()
    FileUtil2__sv_instance = FileUtil2__new_0()
    Return 0
    Return 0
End Function
Function FileUtil2__initFields%(this%)
    FileUtil2__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil2__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil2__uset_streamUtil(this, StreamUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil2__s_getInstance_0%()
    FileUtil2__clinit()
    Return FileUtil2__sget_instance()
    Return 0
    Return 0
End Function
Function FileUtil2__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil2__initFields(this)
    Return 0
    Return 0
End Function
Function FileUtil2__new_0%()
    Local this%
    FileUtil2__clinit()
    this = jnew(jcid_FileUtil2, jsize_FileUtil2)
    FileUtil2__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileUtil2__m_loadFileAsList_3__pOIA%(this%, p_file%, p_max%, p_byteArray1%)
    Local l_file%, l_max%, l_byteArray1%, l_inputStream%, jt_0%, l_e%
    l_file = p_file
    l_max = p_max
    l_byteArray1 = p_byteArray1
    l_inputStream = 0
    Repeat
        l_inputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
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
        jm_put_4__hSOSU(FileUtil2__uget_logUtil(this), jgetf_EXCEPTION(FileUtil2__uget_commonStrings(this)), this, jgetf_ADD(FileUtil2__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_loadFileAsList_3__hOIA(SimpleFileUtil__s_getInstance_0(), l_inputStream, l_max, l_byteArray1)
    Return 0
    Return 0
End Function

