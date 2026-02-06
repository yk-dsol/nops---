package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備群コンボリストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 尹 星晋 初版
 */
public class OpeFstActSptComSotignComboBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComSotignComboBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置群ＣＤです。
     */
    private int sotignCD = NullValueConstants.INT_NULL;
    /**
     * 装置群名称です。
     */
    private String sotignNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComSotignComboBO() {
        super();
    }
    /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群ＣＤ
     */
    public int getSotignCD() {
        return sotignCD;
    }
    /**
     * <p>[概 要] 装置群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCD 装置群ＣＤ
     */
    public void setSotignCD(int newSotignCD) {
        this.sotignCD = newSotignCD;
    }
    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }
    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {
        this.sotignNm = newSotignNm;
    }
}

/*
 * $Log: OpeFstActSptComSotignComboBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
