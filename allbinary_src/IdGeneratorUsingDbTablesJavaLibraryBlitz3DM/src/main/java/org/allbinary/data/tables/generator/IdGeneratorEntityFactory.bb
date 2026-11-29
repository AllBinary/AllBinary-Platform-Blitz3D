; jpackage org.allbinary.data.tables.generator
; jclass IdGeneratorEntityFactory extends Object
Global IdGeneratorEntityFactory__sinit% = 0
Function IdGeneratorEntityFactory__clinit%()
    If (IdGeneratorEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntityFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IdGeneratorEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function IdGeneratorEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function IdGeneratorEntityFactory__new_0%()
    Local this%
    IdGeneratorEntityFactory__clinit()
    this = jnew(jcid_IdGeneratorEntityFactory, jsize_IdGeneratorEntityFactory)
    IdGeneratorEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IdGeneratorEntityFactory__s_getInstance_0%()
    Local jt_0%, l_e%, l_logUtil%, l_commonStrings%
    IdGeneratorEntityFactory__clinit()
    Repeat
        Return IdGeneratorEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_fc24e5e7e4b35861), jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_fc24e5e7e4b35861 "ServerLicenseRequestEntityFactory"

