package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class UdgenAlarmBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "UdgenAlarmBO";

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別ＣＤです。
     */
    private short keihouSbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 警報識別ＣＤです。
     */
    private byte keihoSibtCd = NullValueConstants.BYTE_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private byte keihoSistCd = NullValueConstants.BYTE_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenAlarmBO() {
        super();
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }
    /**
     * <p>[概 要] 警報ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }
    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }
    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public short getKeihouSbtCd() {
        return keihouSbtCd;
    }
    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCd 警報種別ＣＤ
     */
    public void setKeihouSbtCd(short newKeihouSbtCd) {
        this.keihouSbtCd = newKeihouSbtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public byte getKeihoSibtCd() {
        return keihoSibtCd;
    }
    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(byte newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public byte getKeihoSistCd() {
        return keihoSistCd;
    }
    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(byte newKeihoSistCd) {
        this.keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("KeihoId = ");
        sb.append(keihoId);
        sb.append("SotiId = ");
        sb.append(sotiId);
        sb.append("KeihouCd = ");
        sb.append(keihouCd);
        sb.append("KeihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append("KeihoSistCd = ");
        sb.append(keihoSistCd);

        return sb.toString();
    }
}

/*
 * $Log: UdgenAlarmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
