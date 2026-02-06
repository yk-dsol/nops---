package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

/**
 * <p>[概 要] 多発警報マスク解除用BOクラスです。</p>
 * <p>[詳 細] 多発警報マスク解除の要求のためのＢＯクラスです。</p>
 * <p>        多発警報マスク解除の要求がこのクラスを通じてMonitorInfoAlarmMaskUnlockクラスへ渡されます。</p>
 * <p>[備 考] このクラスを利用し、警報キャッシュ上のデータを消します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskUnlockBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskUnlockBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 設定日時です。YYYY/MM/DD HH:MM:SS形式です。
     */
    private String chattSetMdt;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * ビルＩＤです。
     */
    private String bilId;

    /**
     * 発生警報ＩＤ(新)です。
     */
    private String genIdNew;

    /**
     * 発生警報ＩＤ(旧)です。
     */
    private String genIdOld;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskUnlockBO() {
    }

    /**
     * <p>[概 要] 設定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChattSetMdt 設定日時
     */
    public void setChattSetMdt(String newChattSetMdt) {
        chattSetMdt = newChattSetMdt;
    }

    /**
     * <p>[概 要] 設定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定日時
     */
    public String getChattSetMdt() {
        return chattSetMdt;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要]  監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId  監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要]  監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId ビルＩＤ
     */
    public void setBilId(String newBilId) {
        bilId = newBilId;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBilId() {
        return bilId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤ(新)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenIdNew 発生警報ＩＤ(新)
     */
    public void setGenIdNew(String newGenIdNew) {
        genIdNew = newGenIdNew;
    }

    /**
     * <p>[概 要] 発生警報ＩＤ(新)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ(新)
     */
    public String getGenIdNew() {
        return genIdNew;
    }

    /**
     * <p>[概 要] 発生警報ＩＤ(旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenIdOld 発生警報ＩＤ(旧)
     */
    public void setGenIdOld(String newGenIdOld) {
        genIdOld = newGenIdOld;
    }

    /**
     * <p>[概 要] 発生警報ＩＤ(旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ(旧)
     */
    public long getGenIdOld() {
        return Long.parseLong(genIdOld);
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("chattSetMdt = ");
        sb.append(chattSetMdt);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", bilId = ");
        sb.append(bilId);
        sb.append(", genIdNew = ");
        sb.append(genIdNew);
        sb.append(", genIdOld = ");
        sb.append(genIdOld);

        return sb.toString();
    }
}

/*
 * $Log: ManyAlarmMaskUnlockBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */