; jpackage org.allbinary.logic.communication.java.vm.stats
; jclass JvmStatisticsData extends Object
Global JvmStatisticsData__sinit% = 0
Global JvmStatisticsData__sv_JVM_STATISTICS% = 0
Function JvmStatisticsData__sget_JVM_STATISTICS%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_JVM_STATISTICS
    Return 0
End Function
Function JvmStatisticsData__sset_JVM_STATISTICS%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_JVM_STATISTICS = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_NAME% = 0
Function JvmStatisticsData__sget_NAME%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_NAME
    Return 0
End Function
Function JvmStatisticsData__sset_NAME%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_NAME = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_TOTAL_MEMORY_BYTES% = 0
Function JvmStatisticsData__sget_TOTAL_MEMORY_BYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_TOTAL_MEMORY_BYTES
    Return 0
End Function
Function JvmStatisticsData__sset_TOTAL_MEMORY_BYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_TOTAL_MEMORY_BYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES% = 0
Function JvmStatisticsData__sget_TOTAL_MEMORY_KILOBYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES
    Return 0
End Function
Function JvmStatisticsData__sset_TOTAL_MEMORY_KILOBYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES% = 0
Function JvmStatisticsData__sget_TOTAL_MEMORY_MEGABYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES
    Return 0
End Function
Function JvmStatisticsData__sset_TOTAL_MEMORY_MEGABYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_FREE_MEMORY_BYTES% = 0
Function JvmStatisticsData__sget_FREE_MEMORY_BYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_FREE_MEMORY_BYTES
    Return 0
End Function
Function JvmStatisticsData__sset_FREE_MEMORY_BYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_FREE_MEMORY_BYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES% = 0
Function JvmStatisticsData__sget_FREE_MEMORY_KILOBYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES
    Return 0
End Function
Function JvmStatisticsData__sset_FREE_MEMORY_KILOBYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES% = 0
Function JvmStatisticsData__sget_FREE_MEMORY_MEGABYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES
    Return 0
End Function
Function JvmStatisticsData__sset_FREE_MEMORY_MEGABYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_MAX_MEMORY_BYTES% = 0
Function JvmStatisticsData__sget_MAX_MEMORY_BYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_MAX_MEMORY_BYTES
    Return 0
End Function
Function JvmStatisticsData__sset_MAX_MEMORY_BYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_MAX_MEMORY_BYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES% = 0
Function JvmStatisticsData__sget_MAX_MEMORY_KILOBYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES
    Return 0
End Function
Function JvmStatisticsData__sset_MAX_MEMORY_KILOBYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES% = 0
Function JvmStatisticsData__sget_MAX_MEMORY_MEGABYTES%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES
    Return 0
End Function
Function JvmStatisticsData__sset_MAX_MEMORY_MEGABYTES%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES = v
    Return v
    Return 0
End Function
Global JvmStatisticsData__sv_NUMBER_OF_THREADS% = 0
Function JvmStatisticsData__sget_NUMBER_OF_THREADS%()
    JvmStatisticsData__clinit()
    Return JvmStatisticsData__sv_NUMBER_OF_THREADS
    Return 0
End Function
Function JvmStatisticsData__sset_NUMBER_OF_THREADS%(v%)
    JvmStatisticsData__clinit()
    JvmStatisticsData__sv_NUMBER_OF_THREADS = v
    Return v
    Return 0
End Function
Function JvmStatisticsData__clinit%()
    If (JvmStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    JvmStatisticsData__sinit = 1
    Object__clinit()
    JvmStatisticsData__sv_JVM_STATISTICS = jr_str(jls_23e2e829a711725a)
    JvmStatisticsData__sv_NAME = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_ad32e604e17467fc))
    JvmStatisticsData__sv_TOTAL_MEMORY_BYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_762d3b06df85d11e))
    JvmStatisticsData__sv_TOTAL_MEMORY_KILOBYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_b409b3d41ede8a48))
    JvmStatisticsData__sv_TOTAL_MEMORY_MEGABYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_54db8566bae9c2c3))
    JvmStatisticsData__sv_FREE_MEMORY_BYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_37d44bc6938859e4))
    JvmStatisticsData__sv_FREE_MEMORY_KILOBYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_004be76ac0550fe2))
    JvmStatisticsData__sv_FREE_MEMORY_MEGABYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_26635e30aac99f23))
    JvmStatisticsData__sv_MAX_MEMORY_BYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_31dd1414b846cd98))
    JvmStatisticsData__sv_MAX_MEMORY_KILOBYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_9d3da9295caa6443))
    JvmStatisticsData__sv_MAX_MEMORY_MEGABYTES = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_816e8c55a0778879))
    JvmStatisticsData__sv_NUMBER_OF_THREADS = jr_concat(JvmStatisticsData__sget_JVM_STATISTICS(), jr_str(jls_65d565c53226558f))
    Return 0
    Return 0
End Function
Function JvmStatisticsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function JvmStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JvmStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function JvmStatisticsData__new_0%()
    Local this%
    JvmStatisticsData__clinit()
    this = jnew(jcid_JvmStatisticsData, jsize_JvmStatisticsData)
    JvmStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_004be76ac0550fe2 "FREE_MEMORY_KILOBYTES"
; jstr jls_23e2e829a711725a "JVM_STATISTICS_"
; jstr jls_26635e30aac99f23 "FREE_MEMORY_MEGABYTES"
; jstr jls_31dd1414b846cd98 "MAX_MEMORY_BYTES"
; jstr jls_37d44bc6938859e4 "FREE_MEMORY_BYTES"
; jstr jls_54db8566bae9c2c3 "TOTAL_MEMORY_MEGABYTES"
; jstr jls_65d565c53226558f "NUMBER_OF_THREADS"
; jstr jls_762d3b06df85d11e "TOTAL_MEMORY_BYTES"
; jstr jls_816e8c55a0778879 "MAX_MEMORY_MEGABYTES"
; jstr jls_9d3da9295caa6443 "MAX_MEMORY_KILOBYTES"
; jstr jls_ad32e604e17467fc "NAME"
; jstr jls_b409b3d41ede8a48 "TOTAL_MEMORY_KILOBYTES"

